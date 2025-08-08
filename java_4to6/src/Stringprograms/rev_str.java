package Stringprograms;

public class rev_str {
	public void check()
	{
		
		String str="";
		String name="iiiii";
		for(int i=name.length()-1;i>=0;i--)
		{
			 str=str+name.charAt(i);
		}
		System.out.println(str);
		if(str.compareTo (name)==0)
	
		{
			System.out.println("palindrome number");
		}
		else
		{
			System.out.println("not palindrome");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		rev_str ob=new rev_str ();
		ob.check();
	}

}
