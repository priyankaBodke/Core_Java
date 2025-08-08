package Collection;
import java.util.ArrayList;

public class Arraylist1 {
	ArrayList<Integer> ar=new ArrayList<Integer>();
	ArrayList<Character> ar1=new ArrayList<Character>();
	public void arraylistcreation()
	{
		int i;
		ar.add(22);
		ar.add(23);
		ar.add(24);
		ar.add(25);
		ar.add(22);
		System.out.println(ar);
		//print thorogh loop
		for(i=0;i<ar.size();i++) {
			if(ar.get(i)%2==0)
			System.out.print(ar.get(i)+" ");
			
		}
	}
	public void arraylistcreationch()
	{
		int i;
		ar1.add('a');
		ar1.add('b');
		ar1.add('e');
		ar1.add('z');
		System.out.println(ar1);
		//ch=ar1.get(i);
		//if(ar1.get(i)=='a'||ar1=='e'||ar1=='i'||ar1=='o'||ar1=='u')
		for(i=0;i<ar1.size();i++) {
			if(ar1.get(i)=='a'||ar1.get(i)=='e'||ar1.get(i)=='i'||ar1.get(i)=='o'||ar1.get(i)=='u')
				
				{
				 
			
			      System.out.println(""+ar1.get(i)+" ");
				}
			
			else{
				      
				   System.out.println("con"+ar1.get(i)+" ");
			}
		
}}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Arraylist1 ob=new Arraylist1();
		ob.arraylistcreation();
		ob.arraylistcreationch();
	}

}
