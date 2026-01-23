package Collections;
import java.util.*;

public class Example {
	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.remove(3);
		ArrayList<Integer> al1 = new ArrayList<>();
		al1.add(20);
		al1.add(30);
		al1.add(40);
		al1.removeAll(al);
		System.out.println(al1);
		
		// remove
		
		//retain
//		System.out.println(al.retain(al1));
		
		
		// retainAll
//		System.out.println(al.retainAll(al1)); // al1 contains all of al => true
//		System.out.println(al1.retainAll(al)); // al contains all of al1 => false
		
	}
}
