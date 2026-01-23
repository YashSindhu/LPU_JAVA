package hasA_Relation_OnetoMany;

public class MainDriver {
	public static void main(String[] args) {
		 car c = new car();
		 c.setBrand("BMW");
		 System.out.println("Car Brand: " + c.getBrand());
		 for (Tyre t : c.getTyre()) {
	           System.out.println("Tyre Position: " + t.getType());
	     }
	}
}
