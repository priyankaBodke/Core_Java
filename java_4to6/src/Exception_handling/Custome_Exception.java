package Exception_handling;

class custom extends Exception
{
	
	custom(String str)
	{
		super(str);
		
	}
	
	}
public class Custome_Exception 
{
  public void check(int age)throws custom 
  {
	  if(age<=18)
		  throw new custom ("invalid age");
	  else
		  System.out.print("valid");
  }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Custome_Exception ob=new Custome_Exception ();
		try
		{
			ob.check(33);
		}
		catch(custom e)
		{
			System.out.print("not eligibal for vote");
		}
		
	}

}
