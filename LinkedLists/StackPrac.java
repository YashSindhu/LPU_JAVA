package LinkedLists;
import java.util.*;

public class StackPrac {
	public static void main(String[] args) {
		Stack<Integer> s = new Stack<>();
		s.push(10);
		s.push(20);
		s.push(30);
		System.out.println("Stack: "+ s);
		
		s.pop();
		System.out.println("Stack after pop: "+s);
		
		System.out.println("Top element: "+s.peek());
		System.out.println("Is stack empty: "+s.isEmpty());
		
		System.out.println("Position of 10 from top: "+s.search(10));
		
	}
}
