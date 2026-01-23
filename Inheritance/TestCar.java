package Inheritance;

public class TestCar {
	public static void main(String[] args) {
		Wagonr c1 = new Wagonr(false, 5, 20);
		HondaCitty c2 = new HondaCitty(true, 5, 18);
		InnovaCrysta c3 = new InnovaCrysta(false, 7, 15);
		
		System.out.println(c1.getIsSedan()+" "+c1.getSeats()+" "+c1.getMileage());
		System.out.println(c2.getIsSedan()+" "+c2.getSeats()+" "+c2.getMileage());
		System.out.println(c3.getIsSedan()+" "+c3.getSeats()+" "+c3.getMileage());
	}
}
