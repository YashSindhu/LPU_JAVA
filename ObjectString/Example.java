package ObjectString;

// When we create a string using new then it creates referance in heap area.
// When we direct give string literal then it creates referance in String pool/String constant pool.


public class Example {
	public static void main(String[] args) {
		String s1 = "hai";
		String s2 = "bye";
		System.out.println(s1==s2); // compares referance
		System.out.println(s1.equals(s2)); // compares content
		String s3 = new String("hai");
		System.out.println(s1==s3); // compares referance
		System.out.println(s1.equals(s3)); // compares content
	}
}
