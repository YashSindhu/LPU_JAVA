package WrapperClasses;

public class Sample {
	public static void main(String[] args) {
		// Parsing => String to primitive or non primitive.
//		String s = "123Haii"; // will give error
		String s1 = "123";
		int a  = Integer.parseInt(s1);
		System.out.println(a); // "123" => 123 otherwise it will give error like "123Hai" 
		
		String s2 = "123";
		double d = Double.parseDouble(s2);
		System.out.println(d);
		
		String s3 = "756";
		Integer i = Integer.valueOf(s3);
		System.out.println(s3);
		
		// Unparsing => primitive or non primitive to string.
		int a1 = 10;
		String str = String.valueOf(a1);
		System.out.println(a1);
		System.out.println(str);
		
		// Converting Wrapper to string type.
		Integer i1 = 101;
		String str1 = Integer.toString(i1);
		System.out.println(str1);
		
		
		
	}
}
