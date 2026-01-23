package Polymorphism;

public class Child extends Parent{
	static int a = 20;
	String name = "Child";
	static void demo() {
		System.out.println("From child demo");
	}
	public static void main(String[] args) {
		Child c = new Child();
		c.display();
	}
	void display() {
		demo();
		super.demo();
		System.out.println(a);
		System.out.println(super.a);
		System.out.println(name);
		System.out.println(super.name);
	}
}
