package java123;

import java.util.Arrays;

public class numtoarrconvert {
	public void convert(int n)
	{
		
		int rem,i;
		int a[]=new int[4];
	i=n;
	int k=0;
		while(i!=0)
		{
			rem=i%10;
			a[k]=rem;
			k++;
			i=i/10;
			
		}
		System.out.print(Arrays.toString(a));
	}
		public void convert2(int b[])
		{
			int num=0;
			for(int i=0;i<b.length;i++)
			{
				num=num*10+b[i];
			}
			System.out.print("\nnumber is "+num);
		}
		
		
	
	
	
	public static void main(String[] args) {
		int b[]= {1,2,3,4,5};
		int n=1234;
		numtoarrconvert ob=new numtoarrconvert ();
		ob.convert(n);
		ob.convert2(b);
	}

}
