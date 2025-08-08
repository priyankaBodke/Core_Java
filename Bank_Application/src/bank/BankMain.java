package bank;



import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class BankMain {
	public static void main(String[] args) {
		int opt=0;
		Scanner sc=new Scanner(System.in);
		Bank_Account b1=null;
		ArrayList<Bank_Account>banklist=new ArrayList<Bank_Account>();
		do{
			System.out.println("\n 1.add a new bank acoount");
			System.out.println("2.Deposite amount");
			System.out.println("3.WithDraw amount");
			System.out.println("4.Show balance");
			System.out.println("5.Show details");
			System.out.println("10.Exit.");
			System.out.println("Enter your option");
			opt=sc.nextInt();
			switch(opt){
			case 1: System.out.println("Enter acno,name,address,balance");
				int a=sc.nextInt();
				String  n=sc.next();
				String d=sc.next();
				float b=sc.nextFloat();
				b1= new Bank_Account (a,n,d,b);
				banklist.add(b1);
				break;
			case 2:
				System.out.println("enter account number and amount to deposite");
				a=sc.nextInt();
				b=sc.nextFloat();
				Iterator <Bank_Account>i1=banklist.iterator();
				while(i1.hasNext()){
					b1=i1.next();
					if(b1.acno==a){
						b1.deposite(b);
					}
				}
				System.out.println("Amount Deposite  sussfully......");

				break;
			case 3:System.out.println("enter account number and amount to withdraw");
				a=sc.nextInt();
				b=sc.nextFloat();
				/*Iterator <Bank_Account>i2=banklist.iterator();
				while(i2.hasNext())
				{
					b1=i2.next();
					if(b1.acno==a)
					{
						//System.err.println("enter valid account number");
						if(b1.balance>b)
						{
						b1.withdraw(b);
						System.out.println("Amount withdraw  sussfully......");
						}
						else
							System.err.println("insufficiant balnce");
					}
	
				}*/
				for(Bank_Account ba:banklist)
				{
					if(ba.acno==a)
					{
						if(ba.balance>b) {
							ba.withdraw(b);
							System.out.println("Amount withdraw  sussfully......");
						}
						else
							System.err.println("insufficiant balnce");
					}
				}
	
				break;
			case 4:System.out.println("enter account number to show a bank balance");
				a=sc.nextInt();
				for(Bank_Account ba:banklist)
				{
					if(ba.acno==a)
					{
						System.out.println("your balance is "+b1.showbalnce());
					}
					System.err.println("Account Number is not valid Enter valid account Number");
				}
	
				break;
			case 5:
				 
				System.out.println("enter account number to show a bank Deatails");
				a=sc.nextInt();
				for(Bank_Account ba:banklist)
				{
					if(ba.acno==a)
					{
						System.out.println("your details ");
						b1.showdeatails();
					}
					System.err.println("Account Number is not valid Enter valid account Number");
				}
				
				break;
			}

		}while(opt!=10);
	}

}

