package ObjectString;

// if a class isn't having parent it is by default having Object class as parent class.
// it's inside java.lang.Object and contains 11 non-static methods.
// 1. toString()
// 2. equals()
// 3. hashCode()
// 4. getClass()
// 5. wait()
// 6. wait(long l)
// 7. wait(long l, int i)
// 8. getClass()
// 9. clone()
// 10. finalize()
// 11. notify()

public class Student extends Object{
	private int id;
	private String name;
	
	Student(int id, String name){
		this.id = id;
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "Sid: "+id+", Sname: "+name;
	}
	
	@Override
	public boolean equals(Object o) {
		Student s = (Student) o;
		return this.id == s.id && this.name ==s.name;
	}
	
	public static void main(String[] args) {
		Student s1 = new Student(101,"Yash");
		Student s2 = new Student(101,"Yash");
//		System.out.println(s1);
//		System.out.println(s2.toString());
//		System.out.println(s1.equals(s2));
//		
//		System.out.println();
//		System.out.println(s1.hashCode());
//		System.out.println(s2.hashCode());
//
//		System.out.println(s1.hashCode());
//		System.out.println(s2.hashCode());
//		System.out.println(s1.hashCode() == s2.hashCode());
		
		System.out.println(s1.getClass());
		System.out.println(s2.getClass().getName());
		System.out.println(s1.getClass().getSimpleName());
		System.out.println(s1.getClass().getModifiers());
		System.out.println(s1.getClass().getPackageName());
		
	}
}
