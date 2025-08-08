package megha_mam;

import java.util.TreeSet;
import java.util.Iterator;

public class tree_set_example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TreeSet s1=new TreeSet();//no duplicate allow and print in sorted order
		s1.add("Mango");
		s1.add("Apple");
		s1.add("Chiku");
		s1.add("Banana");
		s1.add("Mango");
		Iterator i1=s1.iterator();
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
	}
}
