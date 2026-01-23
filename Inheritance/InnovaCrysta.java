package Inheritance;

public class InnovaCrysta extends AbsCar{
	int mileage;
	InnovaCrysta(boolean isSedan, int seats, int mileage){
		super(isSedan, seats);
		this.mileage = mileage;
	}
	
	@Override
	int getMileage() {
		return mileage;
	}
}
