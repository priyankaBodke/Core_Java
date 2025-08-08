package java123;

public class duplicate {
	public void arraydup(int a[])
	{
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					System.out.print(a[j]+" ");
				}
			}
		}
	}

	public static void main(String[] args) {
	int a[]= {1,2,3,3,4,5,5};
	duplicate ob=new duplicate();
	ob.arraydup(a);

	}

}
