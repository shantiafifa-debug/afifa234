package crms;

public class ClothingPackage extends AidItem  implements Distributable{
    private String sizeRange;
    private boolean isWinterClothing;

    public ClothingPackage(String id, String name, int quantity, int priorityLevel, String sizeRange, boolean isWinterClothing) {
        super(id, name, quantity, priorityLevel);
        this.sizeRange = sizeRange;
        this.isWinterClothing = isWinterClothing;
    }

    @Override
    public String getInfo() {
        return "حزمة ملابس [" + "ID: " + id + ", الاسم: " + name + ", المقاس: " + sizeRange + ", شتوي: " + (isWinterClothing ? "نعم" : "لا") + ", الكمية: " + quantity + "]";
    }

	@Override
	public void assignTo(Beneficiary beneficiary) {
		// TODO Auto-generated method stub
		
	}
}
