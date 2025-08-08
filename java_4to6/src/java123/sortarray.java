package java123;

import java.util.Arrays;

public class sortarray {
	public void numarray(int a[])
	{
		System.out.println("before sort array"+Arrays.toString(a));
		Arrays.sort(a);
		System.out.println("before sort array"+Arrays.toString(a));
	}
	public void strarray(String a1[])
	{
		System.out.println("before sort array"+Arrays.toString(a1));
		Arrays.sort(a1);
		System.out.println("before sort array"+Arrays.toString(a1));
	}

	public static void main(String[] args) {
		int []a= {4,3,6,2,1};
		String []a1= {"shaku","sid","kajal","priyanka"};
		sortarray ob=new sortarray();
		ob.numarray(a);
		ob.strarray(a1);

	}

}
