package LinkedLists;
import java.util.*;

public class QueuePrac {
	public static void main(String[] args) {
		Queue q = new LinkedList();
		q.offer(20);
		q.offer(30);
		q.offer(40);
		q.offer("Hello");
		q.offer(true);
		q.add('a');
		
		System.out.println(q);
		System.out.println("Removed element is: "+q.poll());
		System.out.println("After poll queue: "+q);
		System.out.println("Is Queue empty: "+q.isEmpty());
		System.out.println("Top element: "+q.peek());
		System.out.println(q.contains(true));
		
		
		System.out.println("************Deque*************");
		
		Deque d = new LinkedList(); // new ArrayDeque bcz this is fast and uses resizable array. 
		d.offerFirst(10);
		d.offerLast(20);
		d.add(50);
		d.addFirst(30);
		d.addLast(60);
		System.out.println(d);
		System.out.println(d.peekFirst());
		System.out.println(d.peekLast());
		
		d.pollFirst();
		d.pollLast();
		System.out.println(d);
		
		System.out.println("***********PriorityQueue********");
		PriorityQueue pq = new PriorityQueue();
		 pq.offer(30);
	     pq.offer(10);
	     pq.offer(20);

	     System.out.println(pq);   // internal structure (min-heap)
	     System.out.println(pq.poll()); // removes smallest → 10
	     System.out.println(pq);
		
	     
	     System.out.println("*********ArrayDeque**********");
	     ArrayDeque a = new ArrayDeque(2);
//	     a.remove(); // It will throw exception
	     System.out.println(a.peek());
	     System.out.println(a.poll());
	     System.out.println(a.peekFirst());
	     System.out.println(a.peekLast());
	     
		
	}
}
