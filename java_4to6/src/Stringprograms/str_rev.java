package Stringprograms;

public class str_rev {
public void rev()
{
	
String str="";
String name="siddhi";
for(int i=name.length()-1;i>=0;i--)
{
 str=str+name.charAt(i);	

}
System.out.print(str);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
str_rev ob=new str_rev();
ob.rev();
	}

}
