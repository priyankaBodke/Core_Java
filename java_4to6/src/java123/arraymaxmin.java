package java123;

public class arraymaxmin {
	public void max1(int a[])
	{
		int max=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println("max number is"+max);
	}
	public void min1(int a[])
	{
		int min=a[0];
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<min)
			{
				min=a[i];
			}
		}
		System.out.println("min number is"+min);
	}

	public static void main(String[] args) {
		int a[]= {1,2,3,5,66};
		arraymaxmin  ob=new arraymaxmin();
		ob.max1(a);
		ob.min1(a);
	}

}
