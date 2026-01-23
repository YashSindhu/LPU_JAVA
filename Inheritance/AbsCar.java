package Inheritance;

// An abstract class called Car that contains two variables isSedan and seats, along with two implemented methods getIsSedan() and getSeats(), and one abstract method getMileage() You need to create three child classes -Wagonr, HondaCity, and InnovaCrysta- that extended the car class and provides their own implementation of the getMileage() method.

public abstract class AbsCar {
	private boolean isSedan;
	private int seats;
	
	AbsCar(boolean isSedan, int seats){
		this.isSedan = isSedan;
		this.seats = seats;
	}
	
	public boolean getIsSedan() {
		return isSedan;
	}
	
	public int getSeats() {
		return seats;
	}
	
	abstract int getMileage();
}
