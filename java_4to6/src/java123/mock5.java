package java123;

//4 constructor and 1 0bject
public class mock5 {
	 public void mock5()
	{
		System.out.print("one constructor");
	}
	  public void mock5(int a)
	{     mock5();
		  System.out.print("\nsecond constructor");
		  System.out.print(a);
	}
	 public void mock5(int b,int a)
	{     mock5( a);
		 System.out.print("\nthird constructor");
		 System.out.print(b);
		 System.out.print(a);
	}
	

	public static void main(String[] args) {
		int a=5;int b=4;
		mock5 ob=new mock5();
		//ob.mock5();
		//ob.mock5(a);
		ob.mock5(b,a);
	}

}
