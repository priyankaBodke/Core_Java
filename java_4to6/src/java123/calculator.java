package java123;
import java.util.*;

public class calculator {

	public void add(int a,int b)
	{
		System.out.println("addition is"+(a+b));
	}
	public void sub(int a,int b)
	{
		System.out.println("substraction is"+(a-b));
	}
	public void mul(int a,int b)
	{
		System.out.println("multiplication is"+(a*b));
	}
	public void div(int a,int b)
	{
		System.out.println("divistion is"+(a/b));
	}
	public static void main(String[] args) {
		int a,b;
		Scanner x=new Scanner(System.in);
		calculator ob=new calculator ();
		System.out.println("enter two number");
		a=x.nextInt();
		b=x.nextInt();
		ob.add(a,b);
		ob.sub(a,b);
		ob.mul(a,b);
		ob.div(a,b);
		

	}

}
