package megha_mam;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class linked_hashset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashSet s1=new LinkedHashSet();//maintain the insertion order
		s1.add("Mango");
		s1.add("Apple");
		s1.add("Chiku");
		s1.add("Banana");
		s1.add("Mango");
		s1.add("gavaa");
		Iterator i1=s1.iterator();
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
	}

}
