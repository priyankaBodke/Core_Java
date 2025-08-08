package java123;
import java.util.Scanner;
public class student {
	
	
	public void grade(int m1)
	{
		
		if(m1>=80)
		{System.out.print("A+");}
		else if(m1>=70)
		{System.out.print("B+");}
		else if(m1<=40)
		{System.out.print("F+");}
	}
	
	public static void main(String[] args) {
		Scanner x=new Scanner(System.in);
		int m1;
	    m1=x.nextInt();
		student ob=new student();
		ob.grade(m1);
	}
	
}
