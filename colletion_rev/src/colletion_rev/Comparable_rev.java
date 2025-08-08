package colletion_rev;

import java.util.Map;
import java.util.TreeMap;

public class Comparable_rev {

	public static void main(String[] args) {
		Map<Emp2,Integer> tp=new TreeMap<Emp2,Integer>();
		tp.put(new Emp2(2,"xyz",12), 1);
		tp.put(new Emp2(1,"sid",13), 2);

		tp.put(new Emp2(2,"xxid",13), 2);
		System.out.print(tp);
		

	}

}
class Emp2 implements Comparable<Emp2>{
	int id;
	String name;
	int age;
	public Emp2(int id,String name,int age)
	{
		this.age=age;
		this.id=id;
		this.name=name;
	}
	@Override
	public int compareTo(Emp2 o) {
		int result=this.id-o.id;
		if(result==0)
		result=this.name.compareTo(o.name);
		return result;
	}
	@Override
	public String toString() {
		return "Name :"+name+" "+"Age:"+age+"id"+id;
	}
	
	
}
