package crms;
import java.util.ArrayList;
import java.util.List;
public class Beneficiary extends Person {
    private int familySize;
    private List<String> needs;
    private List<AidItem> receivedItems;

    public Beneficiary(String id, String name, String location, String phone, int familySize) {
        super(id, name, location, phone);
        this.familySize = familySize;
        this.needs = new ArrayList<>();
        this.receivedItems = new ArrayList<>();
    }

    public int getFamilySize() {
    	return familySize; }
    public List<AidItem> getReceivedItems() { 
    	return receivedItems; }
    
    public void addNeed(String need) {
        this.needs.add(need);
    }
    
    public void receiveAid(AidItem item) {
        this.receivedItems.add(item);
    }

    @Override
    public String toString() {
        return "المستفيد [" + super.toString() + ", عدد الأسرة: " + familySize + "]";
    }
   

}
