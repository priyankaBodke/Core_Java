package Exception_handling;
//throws it use on  method signature 
public class Throws_keyword_exception_use {
	public void check(int age) throws ArithmeticException
	{
		if(age<=18)
			throw new ArithmeticException("not valid");
	
	 else
			System.out.print("valid age  ");
	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Throws_keyword_exception_use ob =new Throws_keyword_exception_use();
		try
		{
			ob.check(41);
			
		}
		catch(ArithmeticException e)
		{
			System.out.print(e.getMessage());
		}
	}

}
