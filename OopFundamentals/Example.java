package OopFundamentals;

public class Example {
	public static void demo() {
		System.out.println("From demo...");
	}
	public static void main(String[] args) {
		demo();
		Example.demo();
		Example e = new Example();
		e.demo();
	}
}
