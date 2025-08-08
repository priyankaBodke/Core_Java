package Thead;
//join method first method complet then start second method
//join: This method is used to make one thread wait for the completion of another thread. 
//It's like waiting for a friend to finish their task before moving on together.

class C extends Thread
{
	int i;
	public void run()
	{
		for(i=1;i<=10;i++)
		System.out.println(i*2);
	}
	}
class D extends Thread
{
	int i;
	public void run()
	{
		for(i=1;i<=10;i++)
		System.out.println(i*3);
	}
	}

public class thread_sleep  {

	public static void main(String[] args) {
		// TODO Auto-A method stub
		C ob=new C();
		D ob1=new D();
		try {
		ob.start();
		ob.join();
		}catch (Exception e)
		{
			System.out.print("exception");
		}
      ob1.start();
	}

}
