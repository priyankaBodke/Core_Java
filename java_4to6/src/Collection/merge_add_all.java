package Collection;
//1.merge arralist and array,2.add all by element and index,3.sort arraylist acending and reverce order

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class merge_add_all {

	ArrayList<Integer> al1=new ArrayList(
				Arrays.asList(11,22,33,44)
			);
	ArrayList<Integer> al2=new ArrayList(
			Arrays.asList(100,200)
			);
	int []a= {11,2,3};
	int []b= {111,23};
	ArrayList<Integer>al3=new  ArrayList<Integer>();
	ArrayList<Integer>al4=new  ArrayList<Integer>();
	public void arraymerge()
	{
		for(int i=0;i<a.length;i++)
		{
			al3.add(a[i]);
		}
		for(int i=0;i<b.length;i++)
		{
			al4.add(b[i]);
		}
		System.out.println("arraylist is three "+al3);
		System.out.println("arraylist is three "+al4);
		al3.addAll(al4);
		System.out.println("arraylist 3 and 4 merge "+al3);
		Object [] k=al3.toArray();
		System.out.println("array merge"+Arrays.toString(k));
		
	}
	
	public void merge()
	{
		al1.addAll(al2);
		System.out.println("merge a2 in a1"+al1);
	}
	public void remove(int index)//remove from index
	{
		System.out.println("original "+al1);
		al1.remove(index);
		
		System.out.println("remove from the list index "+al1);
	}
	public void removefromarrayList(int k)//remove by object means particuler number
	{
		System.out.println("original "+al2);
		Integer x=k;
		al2.remove(x);
		System.out.println("original "+al2);
		System.out.println("remove particlure iten"+al2);
		
	}
	public void sort1()
	{
		Collections.sort(al1);
		System.out.println("asending order"+al1);
		Collections.sort(al1,Collections.reverseOrder());
		System.out.println("desending order"+al1);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		merge_add_all  ob=new merge_add_all ();
		ob.merge();
		ob.remove(1);
		ob.removefromarrayList(100);
		ob.sort1();
		ob.arraymerge();
		}

}
