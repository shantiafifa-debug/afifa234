package crms;

public abstract class Person {
	    protected String id;
	    protected String name;
	    protected String location;
	    protected String phone;

	    public Person (String id, String name, String location, String phone) {
	        this.id = id;
	        this.name = name;
	        this.location = location;
	        this.phone = phone;
	    }

	    // Getters
	    public String getId() {
	    	return id; }
	    public String getName() {
	    	return name; }
	    public String getLocation() { 
	    	return location; }
	    public String getPhone() {
	    	return phone; }

	    @Override
	    public String toString() {
	        return "ID: " + id + ", الاسم: " + name + ", الموقع: " + location + ", الهاتف: " + phone;
	    }
}
