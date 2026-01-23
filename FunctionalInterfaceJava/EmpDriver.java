package FunctionalInterfaceJava;
import java.util.*;

class Employee{
	private int eid;
	private String ename;
	private double sal;
	
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}
}

public class EmpDriver {
	public static void main(String[] args) {
		Employee e1 = new Employee();
        e1.setEid(101);
        e1.setEname("Yash");
        e1.setSal(35000);

        Employee e2 = new Employee();
        e2.setEid(102);
        e2.setEname("Aman");
        e2.setSal(22000);

        Employee e3 = new Employee();
        e3.setEid(103);
        e3.setEname("Mona");
        e3.setSal(28000);

        Employee e4 = new Employee();
        e4.setEid(104);
        e4.setEname("Aryan");
        e4.setSal(18000);

        Employee e5 = new Employee();
        e5.setEid(105);
        e5.setEname("Sagar");
        e5.setSal(50000);

        List<Employee> list = new ArrayList<>(Arrays.asList(e1, e2, e3, e4, e5));

        // print employee names where salary > 25000
        list.stream()
            .filter(emp -> emp.getSal() > 25000)  // filter
            .map(emp -> emp.getEname())           // convert to names
            .forEach(System.out::println);        // print names
	}
}
