package java123;

class parent{
	
	public String color="red";
	public void disp()
	{
		System.out.print("this is parent class");
	}
}
public class child_polymorphism extends parent {
	public void disp2() // super keyword access the parent class variable method or constructor
	{
		super.disp();	
		System.out.println("\ntest  "+super.color);
	}

	public static void main(String[] args) {
		
		child_polymorphism ob=new child_polymorphism();
 ob.disp2();
 }

}
