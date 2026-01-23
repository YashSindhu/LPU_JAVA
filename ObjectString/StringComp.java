package ObjectString;

public class StringComp {
	public static void main(String[] args) {
		String s1 = "Yash";
		String s2 = "yash";
		
		System.out.println(s1 == s2);
		System.out.println(s1.equals(s2));
		System.out.println(s1.equalsIgnoreCase(s2));
		System.out.println(s1.compareTo(s2));
		System.out.println(s1.compareToIgnoreCase(s2));
		
		
		// We can give a char arr[] in a string it will convert it into string.
		char arr[] = {'y','a','s','h'};
		String s = new String(arr);
		System.out.println(s);
	}
}
