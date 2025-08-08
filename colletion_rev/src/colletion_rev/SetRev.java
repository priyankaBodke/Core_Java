package colletion_rev;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
//list iteartor it works only list
public class SetRev {
 
	public static void main(String[] args) {
		List <Emp> set1=new LinkedList<Emp>();
		set1.add(new Emp(5,"Siddhi")); 
		set1.add(new Emp(2,"priyanka")); 
		set1.add(new Emp(4,"priyanka")); 
		//Iterator<Emp>ob=set1.iterator();
		ListIterator<Emp>ob1=set1.listIterator();
		while(ob1.hasNext()) {
			Emp ob2=ob1.next();
			System.out.println(ob2.id);
			System.out.println(ob2.name);
		}
		System.out.println("backword");
		while(ob1.hasPrevious()) {
			Emp ob2=ob1.previous();
			System.out.println(ob2.id);
			System.out.println(ob2.name);
		}
		
	
	}

}
class Emp{
	int id;
    String name;
    
    Emp(int id,String name){
    	this.id=id;
    	this.name=name;
    }
	
}

