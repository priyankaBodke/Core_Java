package java123;

public class mock {
	public void rev(int a[])
			{
		int b[]=new int[a.length];
		for(int i=0;i<a.length;i++)
		{
			
			System.out.print(a[i]+" ");
		}
		int s=0;
		for(int i=a.length-1;i>=0;i--)
		{
			b[s]=a[i];
			s++;
		}
		System.out.println();
		for(int i=0;i<b.length;i++)
		{
			System.out.print(b[i]+" ");
		}
			}

	public static void main(String[] args) {
		int a[]= {11,33,44,55};
		mock  ob=new mock ();
		ob.rev(a);

	}

}
