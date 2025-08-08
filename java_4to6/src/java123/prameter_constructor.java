package java123;

public class prameter_constructor {
	int p,q;
	prameter_constructor(int a,int b)
	{
	     p=a;
	     q=b;
		//System.out.print("addition is "+(a+b))
	     }
	public void sum(int a,int b)
	{
		System.out.print("sum is "+(p+q));
	}
	public static void main(String[] args) {
		int a=100,b=100;
		prameter_constructor ob=new prameter_constructor(100,100);
		ob.sum(a,b);
	}

}
