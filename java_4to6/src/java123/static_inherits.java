package java123;
class A
{
	static int a=5,b=6;
	static void sum()
	{
		System.out.println("sum"+(a+b));
	}
	
	}


public class static_inherits extends A
{
	static void disp1()
	{
	System.out.println("this is parent class");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		static_inherits ob=new static_inherits();
		static_inherits.sum();
	    disp1();
		

	}

}
