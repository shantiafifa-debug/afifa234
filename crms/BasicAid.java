package crms;

public class BasicAid extends AidItem {
    public BasicAid(String id, String name, int quantity, int priorityLevel) {
        super(id, name, quantity, priorityLevel);
    }

    @Override
    public String getInfo() {
        return name + " الكمية: " + quantity + " أولوية: " + priorityLevel;
    }
}
