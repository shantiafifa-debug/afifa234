package crms;

import java.util.ArrayList;
import java.util.List;

public class Volunteer extends Person {
    private String assignedSector;
    private List<AidItem> deliveredItems;

    public Volunteer(String id, String name, String location, String phone, String assignedSector) {
        super(id, name, location, phone);
        this.assignedSector = assignedSector;
        this.deliveredItems = new ArrayList<>();
    }
    
    public void addDeliveredItem(AidItem item) {
        this.deliveredItems.add(item);
    }

    @Override
    public String toString() {
        return "المتطوع [" + super.toString() + ", القطاع المسؤول عنه: " + assignedSector + "]";
    }
}