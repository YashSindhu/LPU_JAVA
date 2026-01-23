package ObjectString;

public class Demoo {
	public static void main(String[] args) {
		//concat() - Adding two strings
		String s1 = "Yash ";
		String s2 = "Sindhu";
		String s3 = s1.concat(s2);
		System.out.println(s3);
		
		//length() - to count length of string
		System.out.println("Length of string: "+s3.length());
		
		//charAt() - to get element at specific idx
		System.out.println("Char at idx 0: "+s3.charAt(0));
		
		//compareTo() - to compare strings if s1 > s2 => +ve, s1 < s2 => -ve, s1 == s2 => 0
		System.out.println(s1.compareTo(s2));
		
		//equals() - compares the content and returns true if same content
		System.out.println(s1.equals(s3));
		
		//startsWith() - checks if a string starts with a specific character or not
		System.out.println(s1.startsWith("Y")); // case sensitive
		
		//endsWith() - checks if a string ends with a specific character or not
		System.out.println(s1.endsWith(" "));
		
		//toUpperCase() - makes a string upper case
		System.out.println(s3.toUpperCase());
		
		//toLowerCase() - makes a string lower case
		System.out.println(s3.toLowerCase());
		
		//trim() - removes extra spaces from starting and ending of a string
		System.out.println("Length before trim: "+s1.length());
		System.out.println("Length after trim: "+s1.trim().length());
		
		//split() - it splits a String into an array
		String[] s = s3.split(" ");
		System.out.println(s[1]);
		
		//replace() - it replaces a part of string a char or a substr
		String rep = s1.replace('a', 's');
		System.out.println(rep);
		
		//contains() - it checks if a string contains a specific thing or not
		System.out.println(s3.contains("Yash"));
		
		//indexOf() - it checks index of a str or char in a String and returns the idx
		System.out.println(s1.indexOf('Y'));
		
		// substring() - Used to extract a part of a string
		System.out.println("Substring: " + s3.substring(0, 4));
		
		
	}
}
