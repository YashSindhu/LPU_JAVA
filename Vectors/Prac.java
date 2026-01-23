package Vectors;
import java.util.*;

class Customer{
	int cid;
	String cname;
	Customer(int cid, String cname){
		this.cid = cid;
		this.cname = cname;
	}
	public int getCusId() {
		return cid;
	}
	public void setCusId(int cid) {
		this.cid = cid;
	}
	public String getCusName() {
		return cname;
	}
	public void setCusName(String cname) {
		this.cname = cname;
	}
	
	@Override
	public String toString() {
		return cid+" "+cname;
	}
}

public class Prac {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Vector<Customer> vl = new Vector<>();
		vl.add(new Customer(101,"Yash"));
		vl.add(new Customer(102,"Mona"));
		vl.add(new Customer(103,"Aman"));
		vl.add(new Customer(104,"Aryan"));
		vl.add(new Customer(105,"Sparsh"));
		
		System.out.print("Enter Customer name: ");
		String searchName = sc.nextLine();
		
		Iterator<Customer> it = vl.iterator();
		boolean nameFound = false;
		
		while(it.hasNext()) {
			Customer c = it.next();
			if(c.cname.equals(searchName)) {
				System.out.print("Customer found: ");
				System.out.println(c.cid +" "+c.cname);
				nameFound = true;
				break;
			}
		}
		if(!nameFound) {
			System.out.println("Customer not found");
		}
		
		System.out.print("Enter customer id: ");
		int searchId = sc.nextInt();
		boolean idFound = false;
		
		while(it.hasNext()) {
			Customer c = it.next();
			if(c.cid == searchId) {
				it.remove();
				System.out.println("Customer removed: "+c.cname);
				idFound = true;
				break;
			}
		}
		if(!idFound) {
			System.out.println("Customer not found");
		}
		
		System.out.println("Remaining Customers:");
        for (Customer c : vl) {
            System.out.println(c.cid + " " + c.cname);
        }
        
        sc.close();
		
	}
}
