package Exception_handling;
//throw it thow exception rather than jvm or any method
//used for both check and unckeked exception
//example on runtime and checked exception tiype of exception
public class check_pslindrom_string {

	public void check(String str)
	{
		try {
			if(str==null)
			{
				throw new NullPointerException("not possible");
			}
			else {
				StringBuffer fb=new StringBuffer (str);
				fb.reverse();
				if(str.equals(fb.toString()))
				{
					
					System.out.print("palindrom");
				}
				else
				{
					System.out.print("not palindrome");
				}
				
			}
		}
		catch(NullPointerException e)
		{
			System.out.print("not possible for it");
		}
	}
	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		check_pslindrom_string ob=new check_pslindrom_string();
		ob.check("aaa");
	}

}
