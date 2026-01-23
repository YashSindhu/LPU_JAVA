package Is_A_Relation;

public class Derived extends Base {
	static {
		System.out.println("Child is loaded");
	}
	static void test() {
		System.out.println("From child...");
	}
	public static void main(String[] args) {
		Derived.test();
		Base.demo();
		
	}
}
