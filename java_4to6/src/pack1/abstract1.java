package pack1;
abstract class xyz 
{
	public abstract void disp();
	public void disp2()//concreate method
	{
		
		System.out.println("this is concreate method");
	}
	public abstract void disp3();
}

public class abstract1 extends xyz {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		abstract1 ob=new abstract1();
		ob.disp();
		ob.disp2();
		ob.disp3();
		}
	@Override
	public void disp()
	{
		
		System.out.println("this is abstact method");
	}
	public void disp3()
	{
		
		System.out.println("this is second abstact method");
	}
	

}
