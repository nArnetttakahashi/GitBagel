package dto;

public class UserDTO {
	private String userName;
	private String pass;
	private String mail;
	
	public UserDTO() {};
	public UserDTO(String userName, String pass, String mail) {
		this.userName= userName;
		this.pass = pass;
		this.mail = mail;
	}

	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}

}
