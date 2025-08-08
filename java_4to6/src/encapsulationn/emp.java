package encapsulationn;

public class emp {
	private int age;
	private String name;
	private double salary;
	public int getAge() {
		return age;
	}
	public void setAge(int age) 
	{
		if(age>0)
		{
		this.age = age;
		}
		else
		{
			System.out.println("must enter positive age");
		}
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}

}
