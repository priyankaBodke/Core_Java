package java123;
class parentpoly1
{    int a;
	parentpoly1(int a)
	{
		this.a=a;
		System.out.print("this is parent class constructor ");
		System.out.print(this.a);

	}

}
public class child_polymorphism3 extends parentpoly1 {

		child_polymorphism3()
		{
			super(100);//call super keyword for parent class parametric constructor
		System.out.print("\nthis is child constructor");	
		}
		public static void main(String[] args) {

	     child_polymorphism3 ob=new child_polymorphism3();
			
		}

	}


