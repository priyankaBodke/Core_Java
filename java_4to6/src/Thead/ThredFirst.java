package Thead;
class myThread extends Thread
{
	public void sum ()
	{
		int a=2;
		int b=2;
		System.out.println("sum is"+(a+b)+"\n"+Thread.currentThread().getName());
	}
	public void run()
	{
		
		System.out.println("first thread ");
		sum();
	}
	}
public class ThredFirst {

	public static void main(String[] args) {
		// TODO Auto-j method stub
		myThread ob=new myThread ();
		System.out.println(Thread.currentThread().getName());
		
		ob.start();
		

	}

}
