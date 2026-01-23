package hasA_Relation;

public class Carr {
	private int price;
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
	Carr(int price){
		this.price = price;
	}
	Tyre[] tyres;
	public void create() {
		if(tyres == null) {
			tyres[0] = new Tyre("MRF");
		}
	}
	public Tyre[] getTyres() {
		return tyres;
	}
}
