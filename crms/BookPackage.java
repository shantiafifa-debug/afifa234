package crms;

public class BookPackage extends AidItem  implements Distributable{
    private String subject ;
    private String author;
    private String title;

    public BookPackage(String id, String name, int quantity, int priorityLevel, String subject, String author, String title) {
        super(id, name, quantity, priorityLevel);
        this.subject= subject ;
        this.author = author;
        this.title = title;
    }
    
    @Override
    public String getInfo() {
        return "حزمة كتب [" + "ID: " + id + ", العنوان: " + title + ", المؤلف: " + author + ", الكمية: " + quantity + "]";
    }

	@Override
	public void assignTo(Beneficiary beneficiary) {
		// TODO Auto-generated method stub
		
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}
}
