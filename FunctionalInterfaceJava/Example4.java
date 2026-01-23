package FunctionalInterfaceJava;

import java.util.*;

public class Example4 {
	public static void main(String[] args) {
//		int[] arr = {1,2,3,4,5,6};
//		Arrays.stream(arr).filter(x->x%2!=0).forEach(x->System.out.println(x));
		
		List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,15));
//		list.stream().filter(x->x%3==0 && x%5==0).forEach(System.out::println);
//		list.stream().filter(x->x%2!=0).map(x->x*x).forEach(System.out::println);
		
		List<String> s = new ArrayList<>(Arrays.asList("Yash","Aryan","Aman","Mona","Jatin"));
//		s.stream()
//		 .filter(x -> x.startsWith("a") || x.startsWith("A"))
//		 .forEach(System.out::println);	
		
//		s.stream().map(x->x.toUpperCase()).forEach(System.out::println);
//		s.stream().map(x->x.toLowerCase()).forEach(System.out::println);
		s.stream().filter(x->x.length() > 4).forEach(System.out::println);
	}
}
