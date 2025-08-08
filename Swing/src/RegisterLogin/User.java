package RegisterLogin;

public class User {
String Fname;
String lname;
String mobile;
String email;
String Username;
String password;
public String getFname() {
	return Fname;
}
public void setFname(String fname) {
	Fname = fname;
}
public String getLname() {
	return lname;
}
public void setLname(String lname) {
	this.lname = lname;
}
public String getMobile() {
	return mobile;
}
public void setMobile(String mobile) {
	this.mobile = mobile;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getUsername() {
	return Username;
}
public void setUsername(String username) {
	Username = username;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public User(String fname, String lname, String mobile, String email, String username, String password) {
	super();
	Fname = fname;
	this.lname = lname;
	this.mobile = mobile;
	this.email = email;
	Username = username;
	this.password = password;
}
public User() {
	super();
	// TODO Auto-generated constructor stub
}

}
