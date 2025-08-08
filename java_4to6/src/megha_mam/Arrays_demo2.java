package megha_mam;

import java.util.Arrays;

public class Arrays_demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[]a= {"banana","mango","apple","gava"};
		//System.out.print(a);
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
		//another way to print
		System.out.println();
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
	}

}
