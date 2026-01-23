package StringBuffer;

public class Example {
	public static void main(String[] args) {
		StringBuffer s = new StringBuffer();
		System.out.print("Before Capacity: ");
		System.out.println(s.capacity());
		s.append("Qwertyuixdcvfbgndfghjkdcfvbgn");
		System.out.print("After Capacity: ");
		System.out.println(s.capacity());
		
		// String buffer methods:-
		// Creating StringBuffer object
        StringBuffer sb = new StringBuffer("Yash Sindhu");

        // 1) length() - returns number of characters
        System.out.println("Length: " + sb.length());

        // 2) capacity() - returns current capacity
        System.out.println("Capacity: " + sb.capacity());

        // 3) append() - adds text at the end
        sb.append(" Java");
        System.out.println("After append: " + sb);

        // 4) insert() - inserts text at a specific index
        sb.insert(5, " Kumar");
        System.out.println("After insert: " + sb);

        // 5) reverse() - reverses the string
        sb.reverse();
        System.out.println("After reverse: " + sb);

        // reversing again to restore original order
        sb.reverse();

        // 6) delete() - deletes characters between start and end index
        sb.delete(5, 11);
        System.out.println("After delete: " + sb);

        // 7) deleteCharAt() - deletes character at specific index
        sb.deleteCharAt(4);
        System.out.println("After deleteCharAt: " + sb);

        // 8) replace() - replaces characters between indexes
        sb.replace(0, 4, "Mr");
        System.out.println("After replace: " + sb);

        // 9) charAt() - returns character at given index
        System.out.println("Char at index 1: " + sb.charAt(1));

        // 10) indexOf() - returns index of first occurrence
        System.out.println("Index of 'S': " + sb.indexOf("S"));

        // 11) lastIndexOf() - returns index of last occurrence
        System.out.println("Last index of 'a': " + sb.lastIndexOf("a"));

        // 12) setCharAt() - changes character at specific index
        sb.setCharAt(0, 'D');
        System.out.println("After setCharAt: " + sb);
	}
}
