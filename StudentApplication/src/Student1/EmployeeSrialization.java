package Student1;

import java.io.Serializable;
//Serialization is a marker interface
//marker interface means the interface which does not have any abstract method does not have any singal field
public class EmployeeSrialization implements Serializable {
	
	public EmployeeSrialization(int empid, String empname, float salary) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.salary = salary;
	}
	
	int empid;
	String empname;
	float salary;
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	public EmployeeSrialization() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "EmployeeSrialization [empid=" + empid + ", empname=" + empname + ", salary=" + salary + "]";
	}

}
