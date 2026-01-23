package NonPrimitiveTypeCasting;

public class Employee extends Person {
	int eid;
	String role;
	Employee(String name, String address, int eid, String role){
		super(name, address);
		this.eid = eid;
		this.role = role;
	}
	
	@Override void work() {
		System.out.println("Employee workss..");
	}
	void rest() {
		System.out.println("Employee rest..");
	}
	
	public static void main(String[] args) {
		// Upcasting
		Person p = new Employee("Dingaa","Hydrabad",401,"Developer");
		// Downcasting
		// for this first we have to upcast then downcast
		Employee e1 = (Employee)p;
		
		p.work();
		System.out.println(e1.name);
		System.out.println(e1.address);
		System.out.println(e1.eid); // This will work after downcasting only.
		System.out.println(e1.role);
//		p.rest(); // will give error
	}
}
