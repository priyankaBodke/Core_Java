package Bank;

public class BankAccount {
	 int acno;
	 String acname;
	 String address;
	 float balance;
	 String phone;
	 
	 public BankAccount() {
	  super();
	 }
	 public BankAccount(int acno, String acname, String address, float balance, String phone) {
	  super();
	  this.acno = acno;
	  this.acname = acname;
	  this.address = address;
	  this.balance = balance;
	  this.phone = phone;
	 }
	 public void showDetails() {
	  System.out.println(acno+acname+address+balance);
	 }
	 public void deposit(float amt) {
	  balance=balance+amt;
	 }
	 public void withdraw(float amt) {
	  balance=balance-amt;
	 }
	 public int getAcno() {
	  return acno;
	 }
	 public void setAcno(int acno) {
	  this.acno = acno;
	 }
	 public String getAcname() {
	  return acname;
	 }
	 public void setAcname(String acname) {
	  this.acname = acname;
	 }
	 public String getAddress() {
	  return address;
	 }
	 public void setAddress(String address) {
	  this.address = address;
	 }
	 public float getBalance() {
	  return balance;
	 }
	 public void setBalance(float balance) {
	  this.balance = balance;
	 }
	 public String getPhone() {
	  return phone;
	 }
	 public void setPhone(String phone) {
	  this.phone = phone;
	 }
	 public float showBalance() {
	  return balance;
	 }
	}