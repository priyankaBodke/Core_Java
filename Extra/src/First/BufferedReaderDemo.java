package First;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderDemo {
	int age=23;

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
   BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
   System.out.println("Enter your name :");
   String n=br.readLine();
   System.out.println("Hello !"+ n +" welcome!!!");
   System.out.println("Enter your salary :");
   float s=Float.parseFloat(br.readLine());
   System.out.println("your salary is :"+s);
	}

}
