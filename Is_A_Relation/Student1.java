package Is_A_Relation;

public class Student1 extends Person1{
	static String name = "Dinga";
	int price  = 130;
	public static void main(String[] args) {
//		System.out.println(name);
		Student1 s = new Student1();
		s.display();
	}
	void display() {
		System.out.println(name);
		System.out.println(super.name);
		System.out.println(price);
		System.out.println(super.price);
	
	}
}
