package collection_rev;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class siddhi {
	public static void arraylist()
	{
		ArrayList<Integer> l1=new ArrayList(); 
		l1.add(11);
		l1.add(12);
		l1.add(12);
		l1.addFirst(600);
		l1.addLast(300);
		System.out.println(l1);
		/*for(int i=0;i<l1.size();i++)
		{
			System.out.println(l1.get(i)+" ");
			}
		 Iterator i1=l1.iterator();
		   while(i1.hasNext())
		   {
			   System.out.println(i1.next());
		   }*/
	}
	public static void linkedlist()
	{
		LinkedList<Integer> l1=new LinkedList(); 
		l1.add(11);
		l1.add(12);
		l1.add(12);
		l1.addFirst(500);
		l1.addLast(100);
		l1.add(108880);
		l1.addLast(100);
	
	
		//l1.clear();
		System.out.println(l1);
		/*for(int i=0;i<l1.size();i++)
		{
			System.out.println(l1.get(i)+" ");
			}
		 Iterator i1=l1.iterator();
		   while(i1.hasNext())
		   {
			   System.out.println(i1.next());
		   }*/
	}
	public static void vector()
	{
		Vector l1=new Vector(); 
		l1.add(11);
		l1.add(12);
		l1.add(1);
		l1.addFirst(10);
		l1.addLast(5);
		l1.addLast("sid");
	
	
		//l1.clear();
		System.out.println(l1);
		/*for(int i=0;i<l1.size();i++)
		{
			System.out.println(l1.get(i)+" ");
			}
		 Iterator i1=l1.iterator();
		   while(i1.hasNext())
		   {
			   System.out.println(i1.next());
		 } */ 
	}
	public static void stack()
	{
		List<Integer> l1=new Stack(); 
		l1.add(11);
		l1.add(12);
		l1.add(12);
		//l1.addFirst(600);
		//l1.addLast(300);
		l1.add(1222);
		l1.add(1);
		System.out.println(l1);
		/*for(int i=0;i<l1.size();i++)
		{
			System.out.println(l1.get(i)+" ");
			}
		 Iterator i1=l1.iterator();
		   while(i1.hasNext())
		   {
			   System.out.println(i1.next());
		   }*/
	}
	
	

	public static void main(String[] args) {
		siddhi .arraylist();
		System.out.println();
		siddhi .linkedlist();
		System.out.println();
		siddhi .vector();
		System.out.println();
		siddhi .stack();
	}
	
}
