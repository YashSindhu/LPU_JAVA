package WrapperClasses;

// We store primitive data inside non-primitive class its wrapped inside them.
// AutoBoxing is the automatic conversion of a primitive data type into its 
// corresponding wrapper class object.
// Primitive → Object (Wrapper)

public class AutoBoxing {
	public static void main(String[] args) {
		int a = 10;
		Integer i = a; // This is called Boxing but it happens automatically so its called AutoBoxing.
		System.out.println(a);
		System.out.println(i);
		
		double d = 12.5;
	    Double obj = d;    // AutoBoxing
	    System.out.println(d);
	    System.out.println(obj);
	     
	    boolean flag = true;
	    Boolean obj1 = flag;   // AutoBoxing
	    System.out.println(flag);
	    System.out.println(obj1);
	     
	    char ch = 'A';
	    Character obj2 = ch;   // AutoBoxing
	    System.out.println(ch);
	    System.out.println(obj2);
	     
	}
	// Java automatically converts int → Integer
	// No need to write new Integer(a)
	// This is called AutoBoxing
	
	// Where AutoBoxing is used (IMPORTANT)
	// Collections (Cannot store primitives)
	
	 
	
}
