package Demo;

import java.io.Console;
import java.util.Scanner;

public class ConsolDemo {

	public static void main(String[] args) {
		
        //Console c1=new Console();(1.6 version)
		//Console c1=System.console();
		/*Scanner sc=new Scanner(System.in);
		String ps,un;
		System.out.println("username");
		un=sc.next();
		System.out.println("password");
		ps=sc.next();
		
		if(un.equals("student")&& ps.equals("student123")){
			System.out.print("Welcome");
		}
		else {
			System.out.print("Sorry");
		}*/
		//Console c1=new Console();//(1.6 version)
		Console c1=System.console();
		
		System.out.println("username");
		String un,ps;
		un=c1.readLine();
		System.out.println("password");
		ps=new String(c1.readPassword());//character array convert into string
		if(un.equals("student")&& ps.equals("student123")){
			System.out.print("Welcome");
			//Thread.sleep(20000);
			//new StudentApp();
		}
		else {
			System.out.print("Sorry");
		}
		
	}

}
