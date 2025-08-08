package pack1;
import java.util.*;


class parent1{
	int a,b;
	Scanner x=new Scanner(System.in);
	public void input()
	{
		System.out.print("enter inpute");
		a=x.nextInt();
		b=x.nextInt();
		
	}
	
	
}
public class child1 extends  parent1{
     public void display()
{
	System.out.print(a);
}
	public static void main(String[] args) {
		child1 ob=new child1();
		ob.input();
		ob.display();
	}

}
