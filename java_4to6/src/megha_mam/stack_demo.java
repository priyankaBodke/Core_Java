package megha_mam;
import java.util.Stack;// stack inherited by vector 
public class stack_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Stack s1=new Stack();// last in first out
s1.add(101);
s1.add(1033);
s1.push(111);
s1.push(110);
s1.push(2);
s1.push(100);
s1.push(2);
s1.pop();
System.out.println(s1.size());
System.out.println(s1);
System.out.println(s1.peek());// returns top object without removing 
System.out.println("capacity is : "+s1.capacity());// caacity forst is 10 then after 11 element it is twise and so on...
System.out.println(s1.elementAt(2));
System.out.println(s1.contains(2));
Stack s2=(Stack)s1.clone();
System.out.println(s2);
System.out.println(s1.equals(s2));
System.out.println(s2.getFirst());
System.out.println(s2.getLast());
System.out.print(s2.subList(0, 3)); //0 to 2 give not 3rd palace element give
	}
}
