package java123;

import java.util.Arrays;

public class insertlast {
	public void insert(int a[])
	{
		int k=8,i,pos=1;
		int []a1=new int[a.length+1];
		System.out.print(Arrays.toString(a));
		for(i=0;i<a.length;i++)
		{
			a1[i]=a[i];
		}
		a1[pos]=k;
		for(i=pos+1;i<a1.length;i++)
		{
			a1[i]=a[i-1];
		}
		System.out.println();
		for(i=0;i<a1.length;i++)
		{
			System.out.print(a1[i]+" ");
		}
	}

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		insertlast ob=new insertlast ();
		ob.insert(a);

	}

}
