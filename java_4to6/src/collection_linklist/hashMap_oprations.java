package collection_linklist;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

class foreach implements BiConsumer<Integer,String>
{
	public void accept(Integer t,String s)
	{
		System.out.print("\nthe key is "+t);
		System.out.print("\nthe value is "+s);
		System.out.println(" ");
	}
	}
public class hashMap_oprations {

	  HashMap<Integer,String>hm=new HashMap<Integer,String>();
			
		
			
			
			public void disp()
			{
	hm.put(2,"india");
	hm.put(3,"abc");
	System.out.print(hm);
	Set s=hm.entrySet();//converting to set for travaersal
	Iterator it=s.iterator();
	while(it.hasNext())
	{
		Map.Entry ee=(Map.Entry) it.next();
		System.out.print("\n"+ee.getKey()+"\t"+ee.getValue());
	}
	hm.forEach(new foreach());
			}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		hashMap_oprations  ob=new hashMap_oprations ();
		ob.disp();
		
		
	}

}
