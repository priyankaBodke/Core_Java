package String_buffer;

import java.util.Arrays;

public class string_buidler {
	StringBuilder bf;
	StringBuilder bf1=new StringBuilder("KAJAL");
	public void str_print()
	{
		bf=new StringBuilder("PRIYANKA");
		System.out.println(bf);
		System.out.println(bf1);
	}
	public void str_insert()
	{
		bf.insert(0, "BODKE ");
		System.out.println(bf);
		
	}
	public void str_last()
	{
		bf.append(" SHARAD");
		System.out.println(bf);
		
	}
	public void str_delete()
	{
		bf.delete(0,1);
		System.out.println(bf);
		
	}
	public void palindrome()
	{
		StringBuilder bf3=bf1.reverse();
		if(bf3.equals(bf1))
		System.out.println("palindrome");
		else
			System.out.println("not palindrome");
		
	}
	
	public static void main(String[] args) {
		
		string_buidler ob=new string_buidler ();
		ob.str_print(); 
		ob.str_insert();
		ob.str_last();
		ob.str_delete();
		ob.palindrome();
		
	}

}
