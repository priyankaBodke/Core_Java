package collection_linklist;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.function.Consumer;



class printByname implements Consumer
{
	public void accept(Object t)
	{
		 
		System.out.print(t+" ");
				  
	}
}
public class linklist1 {

	public static void main(String[] args) {
		LinkedList<Integer>li=new LinkedList<Integer>
		(
				Arrays.asList(1,2,3,4,4)
		);
		// TODO Auto-generated method stub
		System.out.println("print linked list using lamda");
		li.forEach(  
				k->System.out.print(k+" "));
		
		System.out.println("\nprint linked list itrator");
		Iterator obj=li.iterator();
		while(obj.hasNext())
		{
			System.out.print(obj.next()+" ");
		}
		System.out.println("\nprint linked list");
		li.forEach(  
				k->System.out.print(k+" "));
		System.out.println("\nprint linked list by calling function");
		li.forEach(new  printByname()); // print by calling function
	}

}
