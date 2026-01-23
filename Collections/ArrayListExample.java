package Collections;
import java.util.*;

public class ArrayListExample {
	public static void main(String[] args) {
		
		// creating non-Generic type of ArrayList
		ArrayList al = new ArrayList();
		al.add(10);
		al.add(20.5);
		al.add("hii");
		al.add('k');
		al.add(true);
		System.out.println(al);
		
		ArrayList al2 = new ArrayList();
		al2.add(15);
		// adding al collection inside al2
		al2.addAll(al);
		System.out.println(al2);
		// Using add(int index. Object o)
		al2.add(3,"hello");
		System.out.println(al2);
		// Using add(int index, collection al)
		al2.addAll(1,al);
		System.out.println(al2);
		
		
	}
}
