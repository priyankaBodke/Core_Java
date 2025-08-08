package collection_linklist;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class practice_likedList {
	/*LinkedList<Integer>li=new LinkedList<Integer>();
	LinkedList<Integer>li1=new LinkedList<Integer>(
			Arrays.asList(11,33,22,44)
			
			);
	public void disp()
	{
	li.add(4);
	li.add(3);
	li.add(5);
	li.add(8);
	li.add(0,9);
	li.remove();
	li.remove(3);
	System.out.print(li+" ");
	li.addAll(li1);
	li.set(0, 55);
	System.out.print(li.size());
	Collections.sort(li);
	System.out.print("\n"+li);
	}*/
	LinkedList<Integer>li=new LinkedList<Integer>();
	LinkedList<Integer>li1=new LinkedList<Integer>(
			Arrays.asList(1,2,3,4,5,2)
			);
	LinkedList<Integer>li2=new LinkedList<Integer>(
			Arrays.asList(1,2,3)
			);
	LinkedList<Integer>li3=new LinkedList<Integer>(
			Arrays.asList(4,5,2,6)
			);
	public void disp2()
	{
		
		li1.add(5);
		li.add(11);
		//li.set(0, 556);
		li.add(0,13);
		li.add(0,12);
		//li.add(13);
		li.add(55);
		li.remove(1);
		Integer k=5;
		li.remove(k);
		//li.clear();
		System.out.print(li.contains(123));
		System.out.print(li+" ");
		
		
		
		System.out.print(li1+" ");
		System.out.println(li1.indexOf(2));
		System.out.println(li1.lastIndexOf(2));
		Collections.sort(li1);
		System.out.print(li1);
		
		li2.add(12);
		System.out.print("original"+li2);
		
	}
	public void disp3() {
		li2.addAll(li3);
		System.out.print("merge"+li2);
		System.out.println("print linked list using lamda");
		li.forEach(  
				k->System.out.print(k+" "));
		}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		practice_likedList ob=new practice_likedList ();
		ob.disp2();
		ob.disp3();
	}

}
