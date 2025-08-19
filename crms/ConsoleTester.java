package crms;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.UUID;

public class ConsoleTester {
    private static AidManagement am = new AidManagement();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = getIntInput("اختار الخيار المناسب ");
            switch (choice) {
                case 1: registerBeneficiary(); break;
                case 2: registerUser(); break;
                case 3: addAidItem(); break;
                case 4: am.showAvailableAid(); break;
                case 5: requestAid(); break; 
                case 6: assignAid(); break;
                case 7: am.viewDistributionReport(); break;
                case 8: System.out.println("خروج من النظام."); break;
                default: System.out.println("خيار غير صحيح حاول مرة أخرى.");
            }
        } while (choice != 8);
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n========= COMMUNITY RESOURCE MANAGEMENT =========");
        System.out.println("1. تسجيل مستفيد");
        System.out.println("2. تسجيل متطوع أو موظف");
        System.out.println("3. إضافة مساعدة جديدة");
        System.out.println("4. عرض المساعدات المتوفرة");
        System.out.println("5. طلب مساعدة (Assign Aid)"); 
        System.out.println("6. تعيين مساعدة");
        System.out.println("7. عرض تقرير التوزيع");
        System.out.println("8. خروج");
        System.out.println("-------------------------------------------------------");
    }
    
    private static void registerBeneficiary() {
        System.out.println("--- تسجيل مستفيد جديد ---");
        String id = UUID.randomUUID().toString().substring(0, 8);
        String name = getStringInput("أدخل الاسم: ");
        String location = getStringInput("أدخل الموقع: ");
        String phone = getStringInput("أدخل رقم الهاتف: ");
        int familySize = getIntInput("أدخل حجم الأسرة: ");
        Beneficiary beneficiary = new Beneficiary(id, name, location, phone, familySize);
        am.registerBeneficiary(beneficiary);
        System.out.println("تم تسجيل المستفيد بنجاح. ID: " + id);
    }
    
    private static void registerUser() {   
    	
    	System.out.println("--- تسجيل متطوع ---");
        String id = UUID.randomUUID().toString().substring(0, 8);
        String name = getStringInput("أدخل الاسم: ");
        String location = getStringInput("أدخل الموقع: ");
        String phone = getStringInput("أدخل رقم الهاتف: ");
        String skills = getStringInput("أدخل المهارات التي يمتلكها المتطوع: ");

        // يفترض أن عندك كلاس Volunteer في crms.model
        Volunteer volunteer = new Volunteer(id, name, location, phone, skills);
        am.registerUser(volunteer);

        System.out.println("تم تسجيل المتطوع بنجاح. ID: " + id);
    }

    private static void addAidItem() {
        System.out.println("--- إضافة مساعدة جديدة ---");
        System.out.println("اختر نوع المساعدة: 1-طعام 2-دواء 3-ملابس 4-كتب");
        int type = getIntInput("النوع: ");
        String id = UUID.randomUUID().toString().substring(0, 8);
        String name = getStringInput("اسم المساعدة: ");
        int qty = getIntInput("الكمية: ");
        int priority = getIntInput("مستوى الأولوية (1-5): ");

        switch(type) {
            case 1: // Food
                LocalDate expiryFood = getDateInput("تاريخ الانتهاء (YYYY-MM-DD): ");
                boolean canned = getStringInput("هل تحتوي على معلبات (نعم/لا): ").equalsIgnoreCase("نعم");
                am.registerAidItem(new FoodPackage(id, name, qty, priority, expiryFood, canned));
                break;
            // Add cases for other types
            default:
                System.out.println("نوع غير صالح.");
                return;
        }
        System.out.println("تمت إضافة المساعدة بنجاح. ID: " + id);
    }

    private static void assignAid() {
        System.out.println("--- تعيين مساعدة لمستفيد ---");
        String beneficiaryId = getStringInput("أدخل ID المستفيد: ");
        String aidItemId = getStringInput("أدخل ID المساعدة: ");
        int quantity = getIntInput("أدخل الكمية المطلوبة: ");
        am.distributeAid(beneficiaryId, aidItemId, quantity);
    }
    
    private static void requestAid() {
        System.out.println("لعرض المساعدات المتاحة، استخدم الخيار 4.");
        System.out.println("لطلب تعيين مساعدة، استخدم الخيار 6.");
    }

    // Helper methods for input
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        int val = sc.nextInt();
        sc.nextLine(); 
        return val;
    }
    private static LocalDate getDateInput(String prompt) {
        while (true) {
            try {
                return LocalDate.parse(getStringInput(prompt));
            } catch (DateTimeParseException e) {
                System.out.println("صيغة التاريخ غير صالحة. الرجاء استخدام YYYY-MM-DD.");
            }
        }
    }
}
