package hasA_Relation;

public class Car2 {
	private String brand;
	private Engine2 e;
	public Car2(String brand,int hp) {
		this.brand = brand;
		this.e = new Engine2(hp);
	}
	public String getBrand() {
		return brand;
	}
	
	public Engine2 getEngine2() {
		return e;
	}
	
}
