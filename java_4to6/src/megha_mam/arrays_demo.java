package megha_mam;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class arrays_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//array
Integer []a1= {12,60,44,55};
System.out.println(a1.length);
//arraylist
List<Integer>a2=Arrays.asList(a1);
System.out.println(a2.contains(55));
Collections.sort(a2);
System.out.println(a2);


	}

}
