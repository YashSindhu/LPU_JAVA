package Inheritance;

public class HondaCitty extends AbsCar{
	int mileage;
	HondaCitty(boolean isSedan, int seats, int mileage){
		super(isSedan, seats);
		this.mileage = mileage;
	}
	
	@Override
	int getMileage() {
		return mileage;
	}
}
