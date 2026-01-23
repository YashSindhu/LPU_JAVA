package Abstraction;

public class CalciVerse2 extends AbstractValVerse2{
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
	double square(double d) {
		return d*d;
	}
}
