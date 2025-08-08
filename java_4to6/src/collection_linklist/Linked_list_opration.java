package collection_linklist;

import java.util.Arrays;
import java.util.LinkedList;

public class Linked_list_opration {

 LinkedList<Integer>li=new LinkedList<Integer>(
		 Arrays.asList(11,22,33,44)
		 );
 public void disp()
 {
	 li.offer(55);
	 System.out.print(li);
	 li.offerFirst(10);
	 System.out.print("\n"+li);
	 li.offerLast(66);
	 System.out.print("\n"+li);
	 System.out.print("\n"+li.peek());
	 System.out.print("\n"+li);
	 System.out.print("\n"+li.peekFirst());
	 System.out.print("\n"+li.peekLast());
	 System.out.print("\n"+li.poll());
	 System.out.print("\n"+li);
	 System.out.print("\n"+li.pollFirst());
	 System.out.print("\n"+li);
	 System.out.print("\n"+li.pollLast());
	 System.out.print("\n"+li);
	 li.push(100);
	 System.out.print("\n"+li);
	 li.pop()0;
	 System.out.print("\n"+li);
	 li.remove();
	 System.out.print("\n"+li);
	 li.remove(2);
	 System.out.print("\n"+li);
	 Integer x=44;
	 li.remove(x);
	 System.out.print("\n"+li);
	 li.add(12);
	 System.out.print("\n"+li);
	 
 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Linked_list_opration ob=new Linked_list_opration();
		ob.disp();
	}

}
