package java123;
//  static synchronization it work on block on class not object
class Table1
{
	synchronized static void printTable(int n)
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println(i*n);
			try {
				
				Thread.sleep(1500);
				
			}catch(Exception e) {} 
		} 
	}

}
class firstt extends Thread
{
	public void run()
	{
	Table1.printTable(4);
	}

}
class first1 extends Thread
{
	public void run()
	{
	Table1.printTable(5);
	}

}

public class static_synchronization {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		firstt t1=new firstt();
		first1 t2=new first1();
		t1.start();
		t2.start();

	}

}
