package model;

public class StaffRegistrationModel {
	
	private int staffId;
	private String staffName;
	private String role;
	private String password;
	private String email;
	
	
	public StaffRegistrationModel(int staffId, String staffName, String role, String password, String email) {
		this.staffId = staffId;
		this.staffName = staffName;
		this.role = role;
		this.password = password;
		this.email = email;
	}


	public StaffRegistrationModel() {
	}


	public int getStaffId() {
		return staffId;
	}


	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}


	public String getStaffName() {
		return staffName;
	}


	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}


	public String getRole() {
		return role;
	}


	public void setRole(String role) {
		this.role = role;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}
	
}
