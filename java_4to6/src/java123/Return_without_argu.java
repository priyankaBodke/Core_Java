package java123;

public class Return_without_argu {

	int a=3,b=4,c=5;
	public int sum()
	{
		return a+b;
	}
	public int max()
	{
		if(a>b && a>c)
			return a;
		else if(b>a && b>c)
			return b;
		else if(c>b && c>a)
			return c;
		else 
			return 0;
		
				
	}
	public static void main(String[] args) {
		
		Return_without_argu ob=new Return_without_argu();
		int d=ob.sum();
		System.out.println("sum is"+d);
		int r=ob.max();
		System.out.println("max is"+r);

	}

}
