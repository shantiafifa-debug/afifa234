package crms;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AidManagement {
    private List<AidItem> aidItems;
    private List<Person> users; // Staff and Volunteers
    private List<Beneficiary> beneficiaries;

    public AidManagement() {
        this.aidItems = new ArrayList<>();
        this.users = new ArrayList<>();
        this.beneficiaries = new ArrayList<>();
    }

    public void registerAidItem(AidItem item) {
        aidItems.add(item);
    }

    public void registerBeneficiary(Beneficiary beneficiary) {
        beneficiaries.add(beneficiary);
    }
    
    public void registerUser(Person user) {
        users.add(user);
    }
    
    public Optional<Beneficiary> findBeneficiaryById(String id) {
        return beneficiaries.stream().filter(b -> b.getId().equals(id)).findFirst();
    }
    
    public Optional<AidItem> findAidItemById(String id) {
        return aidItems.stream().filter(a -> a.getId().equals(id) && a.isAvailable()).findFirst();
    }

    public void distributeAid(String beneficiaryId, String aidItemId, int quantity) {
        Optional<Beneficiary> beneficiaryOpt = findBeneficiaryById(beneficiaryId);
        Optional<AidItem> aidItemOpt = findAidItemById(aidItemId);

        if (beneficiaryOpt.isPresent() && aidItemOpt.isPresent()) {
            Beneficiary beneficiary = beneficiaryOpt.get();
            AidItem item = aidItemOpt.get();

            if (item.getQuantity() >= quantity) {
                item.distribute(quantity);
                beneficiary.receiveAid(item); // Simplified; in a real scenario, you might clone the item.
                System.out.println("تم توزيع " + quantity + " من " + item.getName() + " إلى " + beneficiary.getName());
            } else {
                System.out.println("الكمية المطلوبة غير متوفرة.");
            }
        } else {
            System.out.println("لم يتم العثور على المستفيد أو المساعدة.");
        }
    }

    public void showAvailableAid() {
        System.out.println("\n--- المساعدات المتوفرة ---");
        aidItems.stream()
                .filter(AidItem::isAvailable)
                .forEach(item -> System.out.println(item.getInfo()));
        System.out.println("------------------------\n");
    }

    public void viewDistributionReport() {
        System.out.println("\n--- تقرير التوزيع ---");
        beneficiaries.forEach(b -> {
            System.out.println("المستفيد: " + b.getName() + " (ID: " + b.getId() + ")");
            if (b.getReceivedItems().isEmpty()) {
                System.out.println("  لم يتلق أي مساعدات بعد.");
            } else {
                b.getReceivedItems().forEach(item -> System.out.println("  - استلم: " + item.getName()));
            }
        });
        System.out.println("---------------------\n");
    }

	public void addAid(AidItem aid) {
		aidItems.add(aid);
		
	}
	
	public List<AidItem> getAllAids() {
	    return aidItems;
	}
	public List<Beneficiary> getAllBeneficiaries() {
	    return beneficiaries;
	}

}