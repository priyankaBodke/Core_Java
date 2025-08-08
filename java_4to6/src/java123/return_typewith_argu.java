package java123;

public class return_typewith_argu {

	public int sum(int a,int b)
	{
		return a+b;
	}
	public int arrsum(int a[])
	{
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			sum=sum+a[i];
		}
		return sum;
	}
public int amax(int a[])
{
int m=0;
for(int i=0;i<a.length;i++)
   {
	if(a[i]>m)
	m=a[i];
   }
return m;
	
}
public int amin(int []a)
{
int min=a[0];
for(int i=0;i<a.length;i++)
{
	if(a[i]<min)
	{
		min=a[i];
	}

}
return min;
}
	public static void main(String[] args) {
		int []a= {1,2,3};
		return_typewith_argu ob=new return_typewith_argu();
int k=ob.sum(22,44);
System.out.println("sum is"+k);
int c=ob.arrsum(a);
System.out.println(" array sum is"+c);
int b=ob.amax(a);
System.out.println("max is"+b);
int d=ob.amin(a);
System.out.println("minimum is"+d);
	}




	}


