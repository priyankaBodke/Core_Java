package Stringprograms;
// check string are equal or not by string object
public class str_equql_obj {
	public void check_equal() {
		String s1="name";
		String s2="name";
		if(s1.equals(s2))
		System.out.println("equal string");
		else
			System.out.println("not equal string");
	}
	// string replace (char olderchar,char newchar)replace character in string
	public void  str_replace_char()
	{
		String s1="sriya kashirsager";
		String k=s1.replace('s','p');
		System.out.println(k);
	}
	public void  str_replace_string()
	{
		String s1="sriya kashirsager";
		String k=s1.replace("sriya","priyanka");
		System.out.println(k);
	}
	//it print the substring of given string
	//String substring(int startindex )
	public void subStr()
	{
		String str="siddhi";
		String str2=str.substring(2);
				System.out.println(str2);
	}
	// print sub string start point to end point
	public void subStr_Where()
	{
		String str="siddhi kashirsager";
		String str2=str.substring(0,8);
				System.out.println(str2);
	}
	// converts string into array
	//char[] toCharArray
	public void convert_str_arr()
	{
		String s1="priyanka";
		char []ch =s1.toCharArray();
		for(int i=0;i<ch.length;i++)
		{
			
			System.out.print(ch[i]+" ");
			
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		str_equql_obj ob=new str_equql_obj ();
		ob.check_equal ();
		ob.str_replace_char();
		ob.str_replace_string();
		ob.subStr();
		ob.subStr_Where();
		ob.convert_str_arr();
		
		
	}
	

}
