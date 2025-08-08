package collection_rev;

import java.util.HashSet;

public class set_demo {

	public static void main(String[] args) {
		//set inteface is implemented by classes HashSet,LinkedHasSet,TreeSet
		//HashSet s1=new HashSet();
		//order is not fixed,duplicte not allow
		//not access particulaer element
		HashSet<Integer> s1=new HashSet<Integer>();
		int x=34;
		s1.add(11);
		s1.add(12);
		s1.add(5);
		s1.add(60);
		s1.add(50);
		s1.add(50);
		s1.add(x);//auto boxing(wrapper class)int to Intteger
		System.out.print(s1);//toString build in method call here
		System.out.println();
		for(Integer n: s1)
		{
			System.out.println(n);
		}
		s1.remove(60);
		System.out.println("after remove");
		System.out.print(s1);
	}

}
