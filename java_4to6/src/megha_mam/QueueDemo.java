package megha_mam;
import java.util.PriorityQueue;
import java.util.Queue;
public class QueueDemo {
	public static void main(String[] args) {
		Queue q1=new PriorityQueue();
		/*q1.add(10);
		q1.add(23);
		q1.add(13);
		q1.add(10);
		q1.add(34);
		q1.add(12);
		q1.add(24);
		q1.add(20);
		q1.add(26);
		q1.add(30);
		q1.add(35);
		q1.offer(45);*/
		System.out.println(q1);
		System.out.println(q1.remove(12));
		System.out.println(q1.peek());
		q1.add(36);
		q1.add(37);
		System.out*********************************.println(q1.poll());//Retrieves and removes the head of this queue,or returns null if this queue is empty.
		//Returns:the head of this queue, or null if this queue is empty
		System.out.println(q1.peek());//Retrieves, but does not remove, the head of this queue,or returns null if this queue is empty.
		//Returns:the head of this queue, or null if this queue is empty
	}
}
