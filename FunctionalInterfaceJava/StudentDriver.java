package FunctionalInterfaceJava;

import java.util.*;

class Student{
	int id;
	String name;
	
	Student(int id, String name){
		this.id = id;
		this.name = name;
	}
	
	public String toString() {
		return "Id: "+id+" , Name: "+name;
	}
	
}

public class StudentDriver {
	public static void main(String[] args) {
		List<Student> list = new ArrayList<>();
		list.add(new Student(103, "Aman"));
		list.add(new Student(101, "Yash"));
		list.add(new Student(105, "Aryan"));
		list.add(new Student(102, "Mona"));
		
		System.out.println("Before sorting:");
	    list.forEach(System.out::println);

	    list.sort((s1, s2) -> s1.id - s2.id);

	    System.out.println("\nAfter sorting by ID:");
	    list.forEach(System.out::println);
	}
}
