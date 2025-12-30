package OopFundamentals;

public class Book1Driver {
	public static void main(String[] args) {
		Book1 b1 = new Book1("Stranger Things");
		Book1 b2 = new Book1("Harry Poter");
		b1.count = 3;
		System.out.println(b1.count);
		System.out.println(b2.count); // it will also become 3 because its static and called shadow variable
		Book1 b3 = new Book1("XYZ");
		System.out.println(b3.count);
		Check c = new Check();
		System.out.println(c);
	}
}
