package megha_mam;

import java.util.ArrayList;
import java.util.Scanner;

public class m {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer> a1=new ArrayList<>();
		System.out.println("enter the 5 no");
		for(int i=0;i<5;i++)
		{
			a1.add(sc.nextInt());
			
		}
		System.out.println(a1);

	}

}
