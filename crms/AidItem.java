package crms;

public abstract class AidItem {
    protected String id;
    protected String name;
    protected int quantity;
    protected int priorityLevel;
    protected boolean available;

    public AidItem(String id, String name, int quantity, int priorityLevel) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.priorityLevel = priorityLevel;
        this.available = quantity > 0;
    }

    public void distribute(int qty) {
        if (qty <= this.quantity) {
            this.quantity -= qty;
            if (this.quantity == 0) {
                this.available = false;
            }
        }
    }

    public boolean isAvailable() {
        return available;
    }
    
    public int getQuantity() { 
    	return quantity; }
    public String getId() {
    	return id; }
    public String getName() { 
    	return name; }

    public abstract String getInfo();
}
