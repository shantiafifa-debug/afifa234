package crms;

public class OrganizationStaff extends Person {
    private String role;
    private String organizationName;

    public OrganizationStaff(String id, String name, String location, String phone, String role, String organizationName) {
        super(id, name, location, phone);
        this.role=role ;
        this.organizationName=organizationName;
    }

    @Override
    public String toString() {
        String result = "";
        result += "----- بيانات المتطوع -----\n";
        result += "ID: " + id + "\n";
        result += "الاسم: " + name + "\n";
        result += "الموقع: " + location + "\n";
        result += "الهاتف: " + phone + "\n";
        result += "--------------------------";
        return result;
    }

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getOrganizationName() {
		return organizationName;
	}

	public void setOrganizationName(String organizationName) {
		this.organizationName = organizationName;
	}




}
