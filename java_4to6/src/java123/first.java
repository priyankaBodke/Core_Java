package java123;

import java.util.Arrays;
import java.util.Scanner;

class Arraysorter{
	public void sortarray(int[] arr) {
		System.out.println("array before sort"+Arrays.toString(arr));
		Arrays.sort(arr);
		System.out.println("array after sort"+Arrays.toString(arr));
	}
}
public class first {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner x=new Scanner(System.in);
		int arr[]=new int [5];
		for(int i=0;i<arr.length;i++)
		arr[i]=x.nextInt();
		Arraysorter ob=new Arraysorter();
		
		ob.sortarray(arr);

	}

}
