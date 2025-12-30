package OopFundamentals;

public class Test {
	static int a;
	public static void main(String[] args) {
		System.out.println(a); // direct
		System.out.println(Test.a); // class name
		Test t = new Test();
		System.out.println(t.a);
	}
}
