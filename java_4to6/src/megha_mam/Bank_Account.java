package megha_mam;
/* 
 write java pro create class bank account it should have fileds acno,acname,add,balance
 it should have method  to showbalnce(),deposite(float amt),withdraw(float amt)showdeatail()
 */
public class Bank_Account {
 int acno;
 String acname;
 String add;
 float balance;
 public float showbalnce()
 {
	 return balance;
 }
 public void deposite(float amt)
 {
	 balance=balance+amt;
 }
 public void withdraw(float amt)
 {
	 balance=balance-amt;
 }
 public void showdeatails()
 {
	 System.out.println("---------------------------------"); 
	System.out.println("Acc no : "+acno); 
	System.out.println("Acc name : "+acname); 
	System.out.println("Acc address : "+add); 
	System.out.println("Acc balance : "+balance); 
 }
public Bank_Account(int acno, String acname, String add, float balance) {
	super();
	this.acno = acno;
	this.acname = acname;
	this.add = add;
	this.balance = balance;
}
	

}
