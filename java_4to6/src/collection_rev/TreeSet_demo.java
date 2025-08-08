package collection_rev;

import java.util.TreeSet;

public class TreeSet_demo {
// no duplicate and print in asending /sorting order
	public static void main(String[] args) {
		TreeSet <String>t1=new TreeSet();
		t1.add("banana");
		t1.add("banana");
		t1.add("orange");
		t1.add("gava");
		t1.add("apple");
System.out.print(t1);
TreeSet <Integer>t2=new TreeSet();
t2.add(11);
t2.add(100);
t2.add(500);
t2.add(500);
//t2.add("5000");
System.out.println();
System.out.print(t2);
	}

}
