package String_buffer;
//insert where to and append means insert at last
//take a method string is palindrome or not
public class Str_buff {
	StringBuffer bf ;
	StringBuffer bf1 =new StringBuffer("Siddhi");
	StringBuffer bf3 =new StringBuffer("SyrS");
	public void str(){
		bf=new StringBuffer("priyanka");//this is not declare instatic method only non static
		System.out.println(bf);
		System.out.println(bf1);
		
	}
	public  void insert_first()
	{
		bf.insert(0," Bodke ");
		System.out.println("updated string at first : "+bf);
		bf1.insert(0," Bodke ");
		System.out.println("updated string at first : "+bf1);
	}
	public  void insert_last()
	{
		bf.append(" shared");
		System.out.println("updated string at last : "+bf);
	}
	public  void str_rev()
	{
		bf.reverse();
		System.out.println("reverse of string : "+bf);
	}
	public  void palindrom()
	{      StringBuffer rev= bf3.reverse();
		//StringBuffer bf2= bf3.reverse();
		if(bf3.equals(rev))
		System.out.println("palindrome");
		else
			System.out.println("not palindrome");
		
	}
	public  void strdelete()
	{
		bf.delete(0, 3);
		System.out.println("delete of string : "+bf);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Str_buff  ob=new Str_buff ();
		ob.str();
		ob.insert_first();
		ob.insert_last();
		ob.str_rev();
		ob.palindrom();
		ob.strdelete();
	}

}
