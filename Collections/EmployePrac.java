package Collections;
import java.util.*;

class Employee implements Comparable<Employee>{
	int eid;
	String ename;
	String dept;
	
	Employee(int eid, String ename, String dept){
		this.eid = eid;
		this.ename = ename;
		this.dept = dept;
	}
	
	@Override
	public String toString() {
	    return eid + " " + ename + " " + dept;
	}
	
	@Override
	public int compareTo(Employee e) {
	    return this.ename.compareTo(e.ename);
	} 
	
}

public class EmployePrac {
	public static void main(String[] args) {
		ArrayList<Employee> el = new ArrayList<>();
        el.add(new Employee(103, "Aman", "HR"));
        el.add(new Employee(101, "Yash", "Sales"));
        el.add(new Employee(102, "Aman", "IT"));
        
        System.out.println("Before sorting:");
        for(Employee e : el){
            System.out.println(e);
        }
        
        Collections.sort(el);
        
        System.out.println("\nAfter sorting:");
        for(Employee e : el){
            System.out.println(e);
        }
	}
}
