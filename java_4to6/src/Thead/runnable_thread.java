package Thead;
class abc implements Runnable
{
public void run()	
{
System.out.print("thread thorogh runnable interface");	

}
}

public class runnable_thread {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		abc ob=new abc();
		Thread t1=new Thread(ob);
		t1.start();
		
	}

}
