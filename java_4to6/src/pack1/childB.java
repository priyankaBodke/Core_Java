package pack1;

class parentA
{
	int a[]= {1,2,33,4};
	}
public class childB extends parentA {
	public int  sum()
	{
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			sum=sum+a[i];
		}
		return sum;
	}
	public int max()
	{
		int m=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>m)
			{
				m=a[i];
			}
		}
		return m;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		childB ob=new childB();
		int a=ob.sum();
		System.out.println(a);
		int b=ob.max();
		System.out.println(b);
	}

}
