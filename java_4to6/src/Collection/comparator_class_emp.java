package Collection;

import java.util.ArrayList;

import java.util.Collections;
import java.util.Comparator;

/*class sortByName implements Comparator<emp>{
	public int compare(emp o1,emp o2)
	{
		if(o1.getName().compareTo(o2.getName())==0)
			return 0;
		else if(o1.getName().compareTo(o2.getName())>0 )
			return 1;
		
			else
				return -1;
			
	}
	
}*/
public class comparator_class_emp {

	public static void main(String[] args) {
		ArrayList<emp>kk=new ArrayList<emp>();
		kk.add(new emp(122,"sid",123.44));
		kk.add(new emp(124,"priya",123.44));
		kk.add(new emp(127,"aajal",120.44));
		kk.add(new emp(123,"siddhi",123.44));
		//kk.sort(new sortByName());
		Collections.sort(kk,Comparator.comparing(emp::getName));
		int i;
		for(i=0;i<kk.size();i++)
		{
			System.out.println(kk.get(i).getName()+"\t"+kk.get(i).getId()+"\t"+kk.get(i).getSal());
			
		}



	}

}
