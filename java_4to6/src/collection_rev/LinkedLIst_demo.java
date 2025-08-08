package collection_rev;

import java.util.LinkedList;

public class LinkedLIst_demo {
//duplicated allow
	//order is fixed hence ew cant assces get()
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	     LinkedList <Integer>l1=new LinkedList<Integer>();
	     l1.add(11);
	     l1.add(12);
	     l1.add(10);
	     l1.add(10);
	     System.out.print(l1);
	     System.out.print("\nsecond index present element");
	     System.out.println(l1.get(2));
	     for(int i=0;i<l1.size();i++)
	     {
	    	 System.out.print(l1.get(i)+(" "));
	     }

}
}
