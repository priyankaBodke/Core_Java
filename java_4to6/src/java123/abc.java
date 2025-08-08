package java123;

import java.util.Arrays;

public class abc {
	abc(int a[])
    {
		System.out.print(Arrays.toString(a));
		System.out.println();
		int i,j;
		for(i=1;i<=7;i++)
			{
				for(j=7;j>=i;j--)
					{
		            System.out.print(j+" ");
					}
			System.out.println();

			}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,2,3,4};
      abc ob=new abc(a);
	}

}
