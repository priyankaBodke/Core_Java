package colletion_rev;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Comparator_rev {

	public static void main(String[] args) {
		Set<Book> tp=new TreeSet<Book>(new SortByname());
     tp.add(new Book(8,"Arich dad",150));
     tp.add(new Book(6,"Wings of fire",300));
     tp.add(new Book(5,"Success ",1500));
     System.out.print(tp);
	}
	

}
class Book{
	int id;
	String name;
	int price;
	public Book(int id,String name,int price) {
		this.id=id;
		this.name=name;
		this.price=price;
	}
	public String toString() {
		return "id :"+id+" "+"name :"+name+" "+"price: "+price;
	}
}
class SortByid implements Comparator<Book>{

	@Override
	public int compare(Book o1, Book o2) {
		// TODO Auto-generated method stub
		return o1.id-o2.id;
	}
	
	
	
}
class SortByname implements Comparator<Book>{

	@Override
	public int compare(Book o1, Book o2) {
		// TODO Auto-generated method stub
		return o1.name.compareTo(o2.name);
	}
	
}