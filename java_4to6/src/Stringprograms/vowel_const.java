package Stringprograms;

public class vowel_const {
	public void countt()
	{
		String s="Priyankaa";
		int i=0;
		int countv=0;
		int countc=0;
		char ch=s.charAt(i);//get index and give character in string 
		for(i=0;i<s.length();i++)
		{
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
				countv++;
			else
				countc++;
		}
		System.out.println("vowel :"+countv);
		System.out.println("consolount :"+countc);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		vowel_const ob=new vowel_const();
		ob.countt();
	}

}
