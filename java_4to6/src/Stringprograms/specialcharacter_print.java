package Stringprograms;

public class specialcharacter_print {

	
		public void countt()
		{
			String s="Prikj*&%%$";
			int i=0;
			int countv=0;
			int countc=0;
			int scount=0;
			char ch=s.charAt(i);//get index and give character in string 
			for(i=0;i<s.length();i++)
			{
				for( i=65;i<=90;i++)
				{
					
					System.out.print((char)i+" ");
				}
				for( i=97;i<=122;i++)
				{
					
					System.out.print((char)i+" ");
				}
				
				for( i=33;i<=47;i++)
				{
					
					System.out.print((char)i+" ");
				}
				
			}
			
			
		}

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			specialcharacter_print ob=new specialcharacter_print();
			ob.countt();
		}

	}
