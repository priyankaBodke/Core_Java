package collection_rev;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class removeDupplicat_array {
	public static void removeduplicates(Integer a1[])
	{
		List l1=Arrays.asList(a1);
		LinkedHashSet<Integer> s1=new LinkedHashSet();
		s1.addAll(l1);
		System.out.print(s1.toString());
		System.out.println("\n print by for loop");
		for(Integer n:s1)
		{
			System.out.println(n);
		}
		
	}
	public static void main(String[] args) {
	Integer[]a1= {11,22,33,33,33,44,55,77,77};
	removeduplicates(a1);

	}

}
