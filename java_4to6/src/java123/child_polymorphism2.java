package java123;
class parentpoly
{
	parentpoly()
	{
		System.out.print("this is parent class constructor ");
	}

}

public class child_polymorphism2 extends parentpoly
{
	child_polymorphism2()
	{
		super();//call super keyword for parent class constructor
	System.out.print("\nthis is child constructor");	
	}
	public static void main(String[] args) {

         child_polymorphism2 ob=new child_polymorphism2();
		
	}

}
