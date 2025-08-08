package Collection;
//array covert to array list
import java.util.ArrayList;
import java.util.Arrays;

public class array_to_arraylist_convert {
	int i;
	int[]a= {11,22,33,44};
	ArrayList<Integer>al=new  ArrayList<Integer>();
	public void array()
	{
		for(i=0;i<a.length;i++)
		{
			al.add(a[i]);
		}
		System.out.println("arrayList is "+al);
	}
	public void list_to_arry()//arraylist to array
	{
		al.add(1,99);
		al.add(3,100);
		Object []k=al.toArray();
		System.out.println("array is ="+Arrays.toString(k));//print arrayusing arraytostring()
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		array_to_arraylist_convert ob=new array_to_arraylist_convert ();
		
       ob.array();
       ob.list_to_arry();       }

}
