package colletion_rev;

import java.util.Map;
import java.util.TreeMap;

public class Treemaprev {

	public static void main(String[] args) {
		Map<Student,String>mp=new TreeMap<Student,String>();
   Student one=new Student(1,"sid");
   mp.put(one,"first");
   mp.put(new Student(2,"sid"),"second");
   //System.out.println(mp);
   for (Map.Entry<Student, String> entry : mp.entrySet()) {
	    System.out.println(entry.getKey() + " => " + entry.getValue());
	}
 
}
}
class Student implements Comparable <Student>{
	int id;
	String name;
	Student(int id,String name){
		this.id=id;
		this.name=name;
	}
	@Override
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		int result= this.id-o.id;
		if (result==0)
			return this.name.compareTo(o.name); 
		return result;
	}
	@Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}
