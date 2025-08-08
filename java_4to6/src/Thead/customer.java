package Thead;

class Test{
	int amt=10000;
	synchronized void withdraw(int amt)
	{
		System.out.println("going withdraw");
		if(this.amt<amt)
			System.out.println("less balance... waiting for depostite");
		try 
		{
			wait();
		}catch (Exception e) {}
	
  this.amt=this.amt-amt;
  System.out.println(" withdreaw completed");
  System.out.println(" withdreaw amount ="+this.amt);
}
	synchronized void deposite(int amt)
	{
		
		System.out.println("going to deposite");
		this.amt=this.amt+amt;
		System.out.println("deposite completeed");
		notify();
	}
}
public class customer {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final Test t1=new Test();
		new Thread()
		{
			public void run()
			{
				t1.withdraw(15000);
			}
		}
.start();
new Thread()
{
	public void run()

	{
		t1.deposite(5000);
	}
}
.start();

}
	}



