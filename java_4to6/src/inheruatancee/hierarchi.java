package inheruatancee;
class a
{
	public void sum(int a,int b)
	{
		System.out.println("this base class");
		System.out.println("sum is"+(a+b));
	}

}
class b extends  a
{
	public void sub(int a,int b)
	{
		System.out.println("this child  class 1");
		System.out.println("sub is"+(a-b));
	}

	

}
public class hierarchi extends b{
	public void mul(int a,int b)
	{
		System.out.println("this child  class 2");
		System.out.println("mul is"+(a*b));
	}
	
   int a=10,b=20;
	public static void main(String[] args) {
		b ob=new b();
		hierarchi ob1=new hierarchi();
		ob.sum(10,12);
		ob.sub(11,22);
		ob1.mul(11,0);

}
}
