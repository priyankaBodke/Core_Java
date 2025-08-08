package pack1;
class multi_level1 {
	int a=12,b=6;
	public void disp1()
	{
	System.out.println("this is first class");
	}
}
class multi_level2 extends  multi_level1 
 {
	public void disp2()
	{
	System.out.println("this is second class");
	}
	public void sum()
	{
		System.out.println("sum is"+(a+b));
	}
}

public class multi_level3 extends  multi_level2 {

public void disp3()
{
	System.out.println("sub is"+(a-b));
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		multi_level3 ob=new multi_level3 ();
		ob.disp1();
		ob.disp2();	
		ob.sum();
		ob.disp3();
	
	}

}
