package Interface;

public interface Example {
	// constructor not allowed
//	Example(){
//		System.out.println("Hello from constructor");
//	}
	
	// static method
	static void demo() {
		System.out.println("hiii");
	}
	
	// non-static method => not possible it will be treated as abstract method
//	void test() {
//		System.out.println("Test method");
//	}
	
	int a = 10;
	public static void main(String[] args) {
//		a = 15; // not possible
//		Example e = new Example(); // not possible to create example.
		System.out.println(a);
		
	}
}
