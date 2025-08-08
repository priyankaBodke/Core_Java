package java123;

public class mock2 {
	public void sum(int a1,int b) 
	{
		System.out.print("sum is : "+(a1+b));
	}
	
	public void sum(int a[])
	{ int sum=0;
		for(int i=0;i<a.length;i++)
		{
			sum=sum+a[i];		
			}
		System.out.print(" \n sum of array is : "+sum);
	}
	
	

	public static void main(String[] args) {
		int a1=2,b=3;
		int a[]= {1,2,4,5};
		mock2  ob=new mock2 ();
	     ob.sum(a1,b);
	     ob.sum(a);
	}

}
