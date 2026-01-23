package Is_A_Relation;

public class Sub extends Super{
	static void demo1() {
		System.out.println("From child static...");
	}
	void test1() {
		System.out.println("From child non static....");
	}
	
	public static void main(String[] args) {
		// w.r.t parent className
		Super.demo();
//		Super.test();  //we cannt access non-static without obj
//		Super.demo1(); //child is inheriting from parent not parent inheriting from child
//		Super.test1(); // same as above
		
		System.out.println("******************");
		
		// w.r.t child className
		Sub.demo(); // inheriting from parent that's why it's working
//		Sub.test();  //we cannt access non-static without obj
		Sub.demo1();
//		Sub.test1(); //we cannt access non-static without obj
		System.out.println("******************");
		
		// w.r.t Parent obj ref
		Super sp = new Super();
		sp.demo();
		sp.test();
//		sp.demo1();
//		sp.test1();
		System.out.println("******************");
		
		// w.r.t Child obj ref
		Sub sb = new Sub();
		sb.demo();
		sb.test();
		sb.demo1();
		sb.test1();
		System.out.println("******************");
	}
}
