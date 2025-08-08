package Thead;//P2 P4 P7 P3 P6 P5 P1

class A extends Thread
{
	public void run()
	{
	  System.out.print("1st thread");	
	}

}
class B extends Thread
{
	public void run()
	{
	  System.out.println("2nd thread");	
	}


}
class c extends Thread
{
	public void run()
	{
	  System.out.println("3rd thread");	
	}


}
public class example {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
 A a=new A();
 //a.start();
 B b=new B();
// b.start();
 c cc=new c();
// cc.start();
 System.out.println(a.getPriority());
 System.out.println(b.getPriority());
 System.out.println(cc.getPriority());
 a.setPriority(Thread.MAX_PRIORITY);
 b.setPriority(Thread.MIN_PRIORITY);
 cc.setPriority(Thread.NORM_PRIORITY);
 a.start();
 b.start();
 cc.start();
 System.out.println(a.getPriority());
 System.out.println(b.getPriority());
 System.out.println(cc.getPriority());
	}

}
