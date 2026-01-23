package Collections;
import java.util.*;

public class Example5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Student> als = new ArrayList<>();
		als.add(new Student(101,"Smith"));
		als.add(new Student(102,"Alice"));
		als.add(new Student(103,"King"));
		als.add(new Student(104,"Dinga"));

		Iterator<Student> it = als.iterator();
		System.out.print("Enter sid: ");
		int uSid = sc.nextInt();
		boolean found = false;

		while (it.hasNext()) {
		    Student s = it.next();
		    if (s.sid == uSid) {
		        System.out.println("Student found: " + s.sname);
		        found = true;
		        break;
		    }
		}

		if (!found) {
		    System.out.println("Student not found");
		}

		
//		int searchId = 104;
//	    boolean found = false;
//		for (Student s : als) {
//	        if (s.sid == uSid) {     // compare sid
//	            System.out.println("Student found: " + s.sname);
//	            found = true;
//	            break;
//	        }
//	    }

//	    if (!found) {
//	        System.out.println("Student with ID " + uSid + " not found");
//	    }
		
//		System.out.println(als);
		
//		ArrayList al = new ArrayList();
//		al.add(10);
//		al.add("hii");
//		al.add(23);
//		al.add(10);
//		System.out.println(al.contains(23));
//		System.out.println(al.indexOf(10));
//		System.out.println(al.lastIndexOf(10));
//		System.out.println(al.get(1));
		
	}
}
