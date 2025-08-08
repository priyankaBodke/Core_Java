package java123;


public class polymorphism_method_overloding {
	int a=10;int b=11;
	public void sum()
	{
		System.out.println("sum is  "+(a+b));	
		}
	public void sum(int a)
	{
		int s=0;
		for(int i=0;i<=a;i++)
		{
			s=s+i;
		}
		
		System.out.println("sum is"+s);
		
	}
	public double sum(double a,double b)
	{
		System.out.print("double ");
		return a+b;
	}
	public static void main(String[] args) {
		int a=10;int b=12;
		polymorphism_method_overloding ob=new polymorphism_method_overloding();
		ob.sum();
	    ob.sum(65);
	    double ss=ob.sum(2.33,3.33);
	    System.out.print(ss);
	}

}
