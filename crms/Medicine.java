package crms;

import java.time.LocalDate;

public class Medicine extends ExpirableItem  implements Distributable{
    private boolean prescriptionRequired;

    public Medicine(String id, String name, int quantity, int priorityLevel, LocalDate expiryDate, boolean prescriptionRequired) {
        super(id, name, quantity, priorityLevel, expiryDate);
        this.prescriptionRequired = prescriptionRequired;
    }

    @Override
    public String getInfo() {
        return "دواء [" + super.getInfo() + ", يتطلب وصفة طبية: " + (prescriptionRequired ? "نعم" : "لا") + "]";
    }

	@Override
	public void assignTo(Beneficiary beneficiary) {
		// TODO Auto-generated method stub
		
	}
}