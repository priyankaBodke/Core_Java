package Thead;

public class Thread_animation extends Thread{
	public void getdata(String str)
	{
		
		int i;
		for(i=0;i<str.length();i++)
		{
			try {
			System.out.print(str.charAt(i)+" ");
			Thread.sleep(150);
			
		}catch(Exception e) {}
		}
	}
	public void print(int row)
	{
		for(int i=0;i<=row;i++)
		{
			
				for(int j=1;j<=i;j++)
				{
					try {
						System.out.print(j+" ");
						Thread.sleep(150);
					    }catch(Exception e) { }
			}
		}
	}
	public void run()
	{
		getdata(" Priyanka");
		print(4);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread_animation t1=new Thread_animation();
		t1.start();
		
		
	}

}
