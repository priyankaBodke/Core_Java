package java123;
//compile  time polymorphism 
//static method overloading 
public class polymorphism_method_overloding_static {

	static int a=10, b=11;
	static void sum()
	{
		System.out.println("sum is  "+(a+b));	
		}
	 static void sum(int a)
	{
		int s=0;
		for(int i=0;i<=a;i++)
		{
			s=s+i;
		}
		
		System.out.println("sum is"+s);
		
	}
	static double sum(double a,double b)
	{
		System.out.print("double ");
		return a+b;
	}
	public static void main(String[] args) {
		int a=10;int b=12;
		polymorphism_method_overloding_static ob=new polymorphism_method_overloding_static();
		polymorphism_method_overloding_static.sum();
		polymorphism_method_overloding_static.sum(65);
		double ss=polymorphism_method_overloding_static.sum(2.33,3.33);
	    System.out.print(ss);
	}

}

