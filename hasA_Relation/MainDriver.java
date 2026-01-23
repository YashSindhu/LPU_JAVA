package hasA_Relation;

public class MainDriver {
	public static void main(String[] args) {
//		Engine e = new Engine(1200);
//		Car c = new Car("Maruti",400000,e);
//		System.out.println(c.getBrand());
		Car c=new Car();
		c.getEngine().setHp(1200);
		// System.out.println(c.e.getHp()); //can directly do so,set e as private
		System.out.println(c.getEngine().getHp());
	
	}
}
