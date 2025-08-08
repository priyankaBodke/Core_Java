package Stringprograms;
//string compareTo 
public class str_eql_small_grater {
	
	public void str(String n1,String n2)
	{
		if(n1.compareTo (n2)==0)
			System.out.print("strings are equal");
		else if(n1.compareTo (n2)<0||n1.compareTo (n2)>0)
			System.out.print("strings are not equal");
		else
			System.out.print("both are not string");
	}
	public static void main(String[] args) {
		String n1="priya";
		String n2="PRiya";
		// TODO Auto-generated method stub
		str_eql_small_grater ob=new str_eql_small_grater();
		ob.str(n1,n2);
	}

}
