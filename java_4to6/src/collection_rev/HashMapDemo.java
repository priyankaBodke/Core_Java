package collection_rev;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class HashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  int a[]= {11,22,33,44};
  String a1[]= {
		  "apple","cheri","banana","pineapple"
  };
  HashMap h1=new HashMap();
  for(int i=0;i<a.length;i++)
  {
	  h1.put(a1[i],a[i]);
  }
  System.out.print(h1);
  System.out.println();
  Set s1=h1.entrySet();
  Iterator i1=s1.iterator();
  while(i1.hasNext())
  {
	  System.out.print(i1.next()+("  "));
  }
	}

}
