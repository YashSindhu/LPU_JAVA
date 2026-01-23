package Inheritance;

public class Wagonr extends AbsCar{
	int mileage;
	Wagonr(boolean isSedan, int seats, int mileage){
		super(isSedan, seats);
		this.mileage = mileage;
	}
	
	@Override
	int getMileage() {
		return mileage;
	}
}
