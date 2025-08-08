package megha_mam;

import java.util.Scanner;

public class bank_main {


	public static void main(String[] args) {
		int opt=0;
		Scanner sc=new Scanner(System.in);
		Bank_Account b1=null;
		do
		{
			System.out.println("\n 1.add a new bank acoount");
			System.out.println("2.Deposite amount");
			System.out.println("3.WithDraw amount");
			System.out.println("4.show balance");
			System.out.println("5.show details");
			System.out.println("10.Exite.");
			System.out.println("ENter your option");
			opt=sc.nextInt();
			switch(opt)
			{
			case 1: System.out.println("Enter acno,name,address,balance");
			int a=sc.nextInt();
			String  n=sc.next();
			 String d=sc.next();
			 float b=sc.nextFloat();
			  b1= new Bank_Account (a,n,d,b);
			break;
			case 2:
				System.out.println("enter amout for deposite");
				b=sc.nextFloat();
				b1.deposite(b);
				System.out.println("Amount Deposite  sussfully......");
			break;
			case 3:System.out.println("enter amout for withdraw");
			  b=sc.nextFloat();
			if(b1.balance > b) {
			b1.withdraw(b);
			System.out.println("Amount withdraw sussfully");
			}
			else
				System.err.println("insufficiant balnce");
				break;
			case 4:
				System.out.println("your balance is "+b1.showbalnce());
				break;
			case 5:
				System.out.println("your detail ");
				b1.showdeatails();
				
				break;
			}
			
		}while(opt!=13);
	}

}
