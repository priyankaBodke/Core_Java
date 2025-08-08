
package Student1;

import java.util.Comparator;

public class Student implements Comparable<Student>{
private int roll_no;
private String name;
private String address;
private String mob;
private String email;
private int  fees;
private String course;
private int pending_fees;
private int paid_fees;
public Student(int roll_no, String name, String address, String mob, String email, int fees, String course,
		int pending_fees, int paid_fees) {
	super();
	this.roll_no = roll_no;
	this.name = name;
	this.address = address;
	this.mob = mob;
	this.email = email;
	this.fees = fees;
	this.course = course;
	this.pending_fees = pending_fees;
	this.paid_fees = paid_fees;
}
public int getPaid_fees() {
	return paid_fees;
}
public void setPaid_fees(int paid_fees) {
	this.paid_fees = paid_fees;
}
public int getRoll_no() {
	return roll_no;
}
public void setRoll_no(int roll_no) {
	this.roll_no = roll_no;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public String getMob() {
	return mob;
}
public void setMob(String mob) {
	this.mob = mob;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public int getFees() {
	return fees;
}
public void setFees(int fees) {
	this.fees = fees;
}
public String getCourse() {
	return course;
}
public void setCourse(String course) {
	this.course = course;
}
public int getPending_fees() {
	return pending_fees;
}
public void setPending_fees(int pending_fees) {
	this.pending_fees = pending_fees;
}
public Student(int roll_no, String name, String address, String mob, String email, int fees, String course,
		int pending_fees) {
	super();
	this.roll_no = roll_no;
	this.name = name;
	this.address = address;
	this.mob = mob;
	this.email = email;
	this.fees = fees;
	this.course = course;
	this.pending_fees = pending_fees;
}
@Override
public String toString() {
	return  roll_no +"\t "+ name + "\t"+ address +"\t"+mob +"\t"+ email +"\t "+ fees +"\t "+ course + "\t" +pending_fees+"\t" +
			paid_fees;
}
@Override
public int compareTo(Student s1) {
	if(this.fees > s1.fees) {
		return 1;
		}
	else if (this.fees <s1.fees) {
		return -1;
		}
	return 0;
}

}