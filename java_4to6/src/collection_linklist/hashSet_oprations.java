package collection_linklist;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

public class hashSet_oprations {
	HashSet<Integer> hs=new HashSet<Integer>(
		Arrays.asList(11,22,33,11,44)	);
		HashSet<Integer> hs1=new HashSet<Integer>();
					
			
		
	public void disp()
	{
		hs.add(55);
        System.out.print(hs);
        System.out.print("\n"+hs.clone());
        System.out.print("\n"+hs.contains(22));
        System.out.print("\n"+hs.isEmpty());
        System.out.print("\n"+hs1.isEmpty());
        System.out.print("\n itrator through print ");
        Iterator obj=hs.iterator();
		while(obj.hasNext())
		{
			System.out.print(obj.next()+" ");
			
		}
		hs.remove(11);
		System.out.print("\n"+hs);
		System.out.print("\n"+hs.size());
		hs.clear();
		System.out.print("\n"+hs);
        
        
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		hashSet_oprations ob=new hashSet_oprations();
		ob.disp();
	}

}
