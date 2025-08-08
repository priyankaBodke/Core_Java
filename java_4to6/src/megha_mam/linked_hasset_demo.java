package megha_mam;
import java.util.HashSet;
import java.util.Iterator;
public class linked_hasset_demo {

	public static  void main(String[] args) {
		HashSet s1=new HashSet();//hashset no duplicste allow but randomly print means no index
		s1.add("mango");
		s1.add("Apple");
		s1.add("Chiku");
		s1.add("banana");
		s1.add("mango");
		Iterator i1=s1.iterator();
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
	}

}
