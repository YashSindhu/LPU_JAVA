package Interface;

public class CalVerse1 extends BasicCalci implements AbsCalVerse1{
	public double power(double d, double d1) {
		return Math.pow(d, d1);
	}
	public static void main(String[] args) {
		CalVerse1 c = new CalVerse1();
		System.out.println(c.add(10,10));
		System.out.println(c.sub(5,5));
		System.out.println(c.mul(5,5));
		System.out.println(c.power(2,5));
	}
}
