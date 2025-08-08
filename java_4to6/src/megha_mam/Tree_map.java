package megha_mam;
import java.util.TreeMap;
public class Tree_map {
	public static void main(String[] args) {
		TreeMap m1=new TreeMap();
		m1.put(12345,"siddhi");
		m1.put(23456,"priya");
		m1.put(34567,"kajal");
		m1.put(45678,"shaku");
		m1.put(56789,"dipali");
		//1st way toString
		//order is not fixed duplicate not allowed
		System.out.println(m1);
		System.out.println(m1.get(34567));//write key
		System.out.println(m1.get(3456));//key not existing key then print null
		m1.put(123,null);
		System.out.println(m1);//key null is not allowed value null is allow
	}
}
