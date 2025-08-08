package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class print_sq_arraylist_using_lamda {
	
	public static void main(String[] args) {
		// print array list by using foreach
		ArrayList<Integer> al=new
				ArrayList<Integer>(
				Arrays.asList(1,2,3,4,5,6,7,8,9,10)
				);
		ArrayList<Integer> al2=new
				ArrayList<Integer>(
				Arrays.asList(11,22,33)
				);
		
		System.out.println("number \t square");
		al.forEach(  
				
				k->{
					
				     System.out.println(k+"\t"+k*k);
				}
				);
//print through the iterator have two method next and hasnext
		Iterator obj=al2.iterator();
		while(obj.hasNext())
		{
			System.out.print(obj.next()+" ");
		}
	}
}