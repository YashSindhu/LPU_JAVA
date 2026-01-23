package WrapperClasses;

// Unboxing is the automatic conversion of a wrapper class object
// into its corresponding primitive data type.
// Object (Wrapper) → Primitive

public class Unboxing {
    public static void main(String[] args) {

        Integer i = 10;     // Wrapper object
        int a = i;          // Unboxing
        System.out.println(i);
        System.out.println(a);

        Double obj = 12.5;  // Wrapper object
        double d = obj;     // Unboxing
        System.out.println(obj);
        System.out.println(d);

        Boolean obj1 = true;  // Wrapper object
        boolean flag = obj1;  // Unboxing
        System.out.println(obj1);
        System.out.println(flag);

        Character obj2 = 'A'; // Wrapper object
        char ch = obj2;       // Unboxing
        System.out.println(obj2);
        System.out.println(ch);
    }

    // Java automatically converts Integer → int
    // No need to write i.intValue()
    // This is called Unboxing
}
