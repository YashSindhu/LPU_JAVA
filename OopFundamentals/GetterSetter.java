package OopFundamentals;

public class GetterSetter {
	private double price;
	void setPrice(double price) {
		if(price > 0) {
			this.price = price;
		}
	}
	double getPrice() {
		return this.price;
	}
}
