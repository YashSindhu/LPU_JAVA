package FunctionalInterfaceJava;
import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;

class Examplee{
	String name;
	static public int Sqr(int a) {
		return a*a;
	}
	public void display(Object s) {
		System.out.println(s);
	}
	Examplee(){
		System.out.println("Hello from no arg constructor...");
	}
	Examplee(String name){
		this.name = name;
		System.out.println("Parameterized constructor called with name = " + name);

	}
	
}

public class ExampleDriver {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>(Arrays.asList(10,30,20));
//		for(Integer i : list) {
//			System.out.println(i);
//		}
//		list.forEach(x -> System.out.println(Examplee.Sqr(x)));
//		list.forEach(x->System.out.println(x));
//		
//		Examplee e = new Examplee();
//		list.forEach(e::display);
//		
//		// creating object for no arg constructor
//		Supplier<Examplee> s = Examplee::new;
//		s.get();
		
		// creating obj for parameterized
		Function<String, Examplee> f = Examplee :: new;
		f.apply("Dingaa");
		
		
		
		
	}
}
