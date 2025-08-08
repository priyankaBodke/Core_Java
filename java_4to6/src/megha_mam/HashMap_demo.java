package megha_mam;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public class HashMap_demo {
	public void Hashmap1()
	{
	HashMap m1=new HashMap();
    m1.put("priya",60000);
    m1.put("siddhi",80000);
    m1.put("kajal",70000);
    m1.put("shaku",90000);
    Set s1=m1.entrySet();
    Iterator i1=s1.iterator();
    while(i1.hasNext())
    {
    	Map.Entry e1=(Map.Entry)i1.next();
    	System.out.println(e1.getKey()+"\t \t"+e1.getValue());        	
    }
    System.out.println(m1.get("siddhi"));
	}
	public void LinkedHashmap1()
	{
	LinkedHashMap l1=new LinkedHashMap();
    l1.put("priya",60000);
    l1.put("siddhi",80000);
    l1.put("kajal",70000);
    l1.put("shaku",90000);
    Set s1=l1.entrySet();
    Iterator i1=s1.iterator();
    while(i1.hasNext())
    {
    	Map.Entry e1=(Map.Entry)i1.next();
    	System.out.println(e1.getKey()+"\t \t"+e1.getValue());        	
    }
    System.out.println(l1.get("siddhi"));
	}
	public static void main(String[] args) {
		
		HashMap_demo h1=new HashMap_demo();
		System.out.println("hash map");//order preserved
		h1.Hashmap1();
		System.out.println("hash linked map");//order preserved
		h1.LinkedHashmap1();
	}
}
