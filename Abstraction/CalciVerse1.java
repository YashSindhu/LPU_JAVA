package Abstraction;

public class CalciVerse1 extends AbstractCalVerse1{
	@Override
	int add(int a, int b) {
		return a+b;
	}
	
	@Override
	int sub(int a, int b) {
		return a-b;
	}
	
	@Override
	int mul(int a, int b) {
		return a*b;
	}
	
	@Override
	double power(double d, double d1) {
		return Math.pow(d, d1);
	}
	
	public static void main(String[] args) {
		CalciVerse1 c = new CalciVerse1();
		System.out.println("Add: "+c.add(5,5));
		System.out.println("Sub: "+c.sub(5,5));
		System.out.println("Mul: "+c.mul(5,5));
		System.out.println("Pow: "+c.power(5,2));
		
	}
}
