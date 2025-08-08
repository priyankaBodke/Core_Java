package Collection;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Consumer;

class printByname implements Consumer
{
	public void accept(Object t)
	{
		 /* int k=2;
		  int m=(int)t;                //if (t instanceof Integer && (Integer) t % 2 == 0) //copy past kel mi
				  if(m%2==0) {
		System.out.print(t+" ");
				  }*/
	}
}
public class custome_consumer {

	public static void main(String[] args) {
		// print array list by using foreach
		ArrayList<Integer> al=new
				ArrayList<Integer>(
				Arrays.asList(11,22,33,44)
				);
		al.forEach(new  printByname()); // print by calling function
		al.forEach(  
				k->System.out.println("print using lamda"+k));// print using lamda method */
		al.forEach(  
				k->{
					if(k%2==0)
					System.out.println(k);
				}
				);

	}

}
