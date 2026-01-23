package LinkedLists;
import java.util.*;

class Employee{
	int eid;
	String ename;
	Employee(int eid, String ename){
		this.eid = eid;
		this.ename = ename;
	}
	
	@Override
	public String toString() {
		return eid+" "+ename;
	}
}

public class Prac {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		LinkedList<Employee> ll = new LinkedList<>();
		ll.add(new Employee(101, "Sam"));
		ll.add(new Employee(102, "Alex"));
        ll.add(new Employee(103, "John"));
        System.out.println(ll);
        
        System.out.println("Initial Employees: ");
        for(Employee e: ll) {
        	System.out.println(e.eid + " "+e.ename);
        }
        System.out.println();
        
        System.out.print("Enter employee id to remove: ");
        int searchId = sc.nextInt();

        Iterator<Employee> it = ll.iterator();
        boolean found = false;
        
        while (it.hasNext()) {
            Employee e = it.next();
            if (e.eid == searchId) {
                it.remove();
                found = true;
                System.out.println("Employee removed: " + e.ename);
                break;
            }
        }

        if (!found) {
            System.out.println("Employee not found");
        }
        System.out.println();
        
        System.out.println("Remaining Employees:");
        for (Employee e : ll) {
            System.out.println(e.eid + " " + e.ename);
        }
        
        sc.close();
		
	}
}
