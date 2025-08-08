package Exception_handling;
//throw is unchecked exception/
//programmwer throw the exception
public class age_exception {

	public void check(int age)
	{
		if(age<=18)
		throw new ArithmeticException("not valid for vote");
		else
		{
			System.out.print("valid for vote");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		age_exception ob=new age_exception();
		try
		{
			ob.check(14);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}

}
