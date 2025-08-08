package java123;

public class abc1 {
	abc1()
	{
		System.out.println("non parametric");
	}
	abc1(int a)
	{
		this();
		System.out.println("value of a"+a);
	}
	abc1(int a,int b)
	{ 
		this(13);
	System.out.println("value os a"+a+"and b"+b);
	}
	public static void main(String[] args) {
		abc1 ob=new abc1(11,12);

	}

}
