package Collections;
import java.util.*;

public class Example2 {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(10);
		al.add(2.5);
		al.add('k');
		al.add(25);
		al.add("hii");
		al.add(new Student(101,"Yash"));
		Student s = new Student(102,"Sindhu");
		al.add(s);
		System.out.println(al);
	}
}
