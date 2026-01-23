package FunctionalInterfaceJava;
import java.util.*;

public class Example3 {
	public static void main(String[] args) {
		HashMap<Integer, String> map = new HashMap<>();
//		map.put(101, "Dingiluuu");
//		map.put(102, "Tingiluuu");
//		map.put(103, "Chengiluuu");
//		map.forEach((k,v)->System.out.println(k+" , "+v));
		
		List<Integer> list = new ArrayList(Arrays.asList(20,12,30,34,23));
		list.add(111);
//		list.sort((a,b)->a-b); // sorting using lambda
//		System.out.println(list);
//		list.removeIf(x->x%2==0);
		
//		list.replaceAll(x->x*3);
//		list.replaceAll(x->x%2==0?0:x);
//		System.out.println(list);
		
		// Take a string type of list and add 4 elements
		List<String> ls = new ArrayList(Arrays.asList("Yash","Aryan","Aman","Mona","aaaaAA"));
//		System.out.println(ls);
//		ls.replaceAll(x->x.toUpperCase());
//		System.out.println(ls);
//		ls.replaceAll(x->x.length()>4?x.substring(0,3):x);
//		System.out.println(ls);
		ls.replaceAll(x->x.replace('a', '*').replace('A','*'));
		System.out.println(ls);
		
		
	}
}
