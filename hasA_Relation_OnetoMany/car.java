package hasA_Relation_OnetoMany;

public class car {
	private String brand;
	private Tyre[] tyre = {new Tyre("Front left"),new Tyre("Front right"),new Tyre("Rear left"),new Tyre("Rear right")};
	
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public String getBrand() {
		return brand;
	}
	public Tyre[] getTyre() {
		return tyre;
	}
	
}
