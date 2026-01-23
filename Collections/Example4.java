package Collections;
import java.util.*;

public class Example4 {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(10);
		al.add(15);
		al.add(22);
		al.add(30);
//		Iterator i = al.iterator();
//		System.out.println(i.next());
//		System.out.println(i.next());
//		System.out.println(i.next());
//		System.out.println(i.next());
//		System.out.println(i.next());
		
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}
//		
		// Forward from index 3
		ListIterator l = al.listIterator(3);
		while (l.hasNext()) {
			System.out.println(l.next());
		}

		System.out.println("*********************");

		// Backward from index 3
		ListIterator it = al.listIterator(3);
		while (it.hasPrevious()) {
		            System.out.println(it.previous());
		}
		
	}
	
	
}
