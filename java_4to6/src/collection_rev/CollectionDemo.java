package collection_rev;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class CollectionDemo {

	public static void addElement(List mylist)
	{
		mylist.add(12);
		mylist.add(13);
		System.out.print(mylist);
	}
	public static void main(String[] args) {
	
    ArrayList list1=new ArrayList();
    Vector v1=new Vector();
    Stack s1=new Stack();
    LinkedList list2=new LinkedList();
    //adding elements here
    System.out.println("adding in stack");
    addElement(s1);// static method no need to create object
    System.out.println("\nadding linked list");
    addElement(list2);
    System.out.println("\nadding vector");
    CollectionDemo.addElement(v1);
	}

}
