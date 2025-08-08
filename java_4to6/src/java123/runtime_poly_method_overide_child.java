package java123;
// function overloading in run time poly without use super using up casting
class parent_m
{
public void disp()	
{
	System.out.print("parent class");
	}

}
public class runtime_poly_method_overide_child extends parent_m {
	public void disp()	
	{   
		//super.disp();without super we acees
	System.out.print("\nchild class");
		}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		parent_m ob=new parent_m();
		ob.disp();
		//run time polymorphism//upcasting
		parent_m ob1=new  runtime_poly_method_overide_child ();
		ob1.disp();
	}

}
