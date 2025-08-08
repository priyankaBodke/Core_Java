package Stringprograms;

public class no_rev {

	public void rev()
	{
		
	String str="";
	String name="12345";
	for(int i=name.length()-1;i>=0;i--)
	{
	 str=str+name.charAt(i);	

	}
	System.out.print("reverse "+str);
	}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
	no_rev ob=new no_rev();
	ob.rev();
		}

	}

