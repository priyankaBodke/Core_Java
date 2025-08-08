package java123;

import java.util.Arrays;

public class arraycopy {
	public void copy(int a[])
	{
		int [] k=Arrays.copyOf(a,a.length);
		System.out.print("array a is"+Arrays.toString(k));
		System.out.println();
		System.out.print(Arrays.toString(k));
		
	}


	public static void main(String[] args) {
		int a[]= {12,33,44,55,21};
		arraycopy ob=new arraycopy();
		ob.copy(a);
	}

}
