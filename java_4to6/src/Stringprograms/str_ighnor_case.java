package Stringprograms;
//capital small are same ighnor case
public class str_ighnor_case {

			
		public void str(String n1,String n2)
		{
			if(n1.compareToIgnoreCase(n2)==0)
				System.out.print("strings are equal");
			else if(n1.compareToIgnoreCase (n2)<0||n1.compareToIgnoreCase(n2)>0)
				System.out.print("strings are not equal");
			else
				System.out.print("both are not string");
		}
		public static void main(String[] args) {
			String n1="priya";
			String n2="PRIYA";
			// TODO Auto-generated method stub
			str_ighnor_case ob=new str_ighnor_case();
			ob.str(n1,n2);
		}

	}
