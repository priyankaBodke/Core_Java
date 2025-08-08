package java123;

public class multi_const_call {
	public void disp1()
	{
		System.out.print("first method");
	}
	public void disp2()
	{   disp1();
		System.out.print("second method");
	}
	public void disp3()
	{
		disp2();
		System.out.print("third method");
	}

	public static void main(String[] args) {
	
		multi_const_call ob=new multi_const_call();
	  ob.disp3();
	}

}
