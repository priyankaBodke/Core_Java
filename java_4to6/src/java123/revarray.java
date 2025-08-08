package java123;

public class revarray {
	
	public void rev(int a[])
	{
		int b[]=new int[a.length];
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
		int k=0;
		for(int i=a.length-1;i>=0;i--)
		{
			b[k]=a[i];
			k++;
		}
		System.out.println();
		for(int i=0;i<b.length;i++)
		{
		System.out.print(b[i]+" ");
		}
	}

	public static void main(String[] args) {
		int a[]= {1,3,4,5};
		revarray ob=new revarray();
		ob.rev(a);
	}

}
