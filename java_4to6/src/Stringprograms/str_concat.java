package Stringprograms;
//concat two string in new string
public class str_concat {
	String name="Priyanka";
	String name2="siddhi kashirsager";
public void str_con()
{
	String name3=name.concat(" "+name2);
	System.out.print(name3);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		str_concat ob=new str_concat();
		ob.str_con();
	}

}
