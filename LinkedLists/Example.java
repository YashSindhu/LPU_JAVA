package LinkedLists;
import java.util.*;

public class Example {
	public static void main(String[] args) {
		LinkedList<Integer> l= new LinkedList<>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
//		System.out.println("Initial LinkedList: ");
//		System.out.println(l);
		
		// LinkedList methods:-
//		System.out.println(l.get(1));
//		System.out.println("Size of LinkedList before removing: "+l.size());
//		System.out.println(l.remove(3));
//		System.out.println("Size of LinkedList after removing: "+l.size());
//		System.out.println(l);
		
		// Queue/Deque methods:-
//		l.addFirst(50);
//		System.out.println("After adding in first:");
//		System.out.println(l);
//		
//		l.addLast(5);
//		System.out.println("After adding in last: ");
//		System.out.println(l);
//		
//		l.removeFirst();
//		System.out.println("After removing first: ");
//		System.out.println(l);
//		
//		l.removeLast();
//		System.out.println("After removing last: ");
//		System.out.println(l);
//		
//		System.out.println("Fist element of LinkedList: "+l.getFirst());
//		System.out.println("Last element of LinkedList: "+l.getLast());
		
		// LinkedList as Queue:- (First in First Out)
		LinkedList<Integer> q = new LinkedList<>();
		q.offer(10);
		q.offer(20);
		q.offer(30);
//		System.out.println("Initial Queue: ");
//		System.out.println(q);
//		System.out.println(q.poll()); // => will remove the element which is inserted in first place.
//		System.out.println("Element at peek is: "+q.peek()); // => will give the element which is inserted in the first place.
//		System.out.println("Queue after poll: ");
//		System.out.println(q);
		
		// LinkedList as Stack:- (Last in First Out)
		LinkedList<Integer> s = new LinkedList<>();
		s.push(10);
		s.push(20);
		s.push(30);
//		System.out.println("Initial Stack: "+s);
//		System.out.println("Poping: "+s.pop());
//		System.out.println("Stack after pop: "+s);
		
		
		// Traversing a LinkedList:-
		// 1.) Using for each loop 
		System.out.print("Using for loop: ");
		for(int i: l) {
			System.out.print(i+" ");
		}
		System.out.println();
		System.out.println("----------------------");
		
		// 2.) Using iterator
		System.out.print("Using iterator: ");
		Iterator<Integer> it = l.iterator();
		while(it.hasNext()) {
			System.out.print(it.next()+" ");
		}
		
		System.out.println();
		System.out.println("----------------------");
		
		
		// 3.) Using ListIterator:-
		ListIterator<Integer> li = l.listIterator();
		// forward:-
		System.out.print("Using ListIterator in forward: ");
		while(li.hasNext()) {
			System.out.print(li.next()+" ");
		}
		
		System.out.println();
		
		//  backward:-
		System.out.print("Using ListIterator in backward: ");
		while(li.hasPrevious()) {
			System.out.print(li.previous()+" ");
		}
	}
}
