package crms;

import java.time.LocalDate;

public class FoodPackage extends ExpirableItem  implements Distributable{
    private boolean containsCannedGoods;

    public FoodPackage(String id, String name, int quantity, int priorityLevel, LocalDate expiryDate, boolean containsCannedGoods) {
        super(id, name, quantity, priorityLevel, expiryDate);
        this.containsCannedGoods = containsCannedGoods;
    }
    
    @Override
    public String getInfo() {
        return "طرد غذائي [" + super.getInfo() + ", يحتوي على معلبات: " + (containsCannedGoods ? "نعم" : "لا") + "]";
    }

	@Override
	public void assignTo(Beneficiary beneficiary) {
		// TODO Auto-generated method stub
		
	}
}