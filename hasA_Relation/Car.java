package hasA_Relation;

public class Car {
//	private String brand;
//	private int price;
//	private Engine e ;
//	public Car(String brand, int price, Engine e) {
//		this.brand = brand;
//		this.price = price;
//		this.e = e;
//	}
//	public String getBrand() {
//		return brand;
//	}
//	public int getPrice() {
//		return price;
//	}
//	public Engine getEngine() {
//		return e;
//	}
	private String brand;


	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	//dependent ref as a property
	//early means at time of creation only when car is created...engine obj is created
	//storing engine ref inside car as a property
	//early instantiation-> initializer
	//take constructor or setter or getters
	private Engine e=new Engine();
	//getter method to return engine reference
	public Engine getEngine() {
		return e; //return engine reference
	}
}
