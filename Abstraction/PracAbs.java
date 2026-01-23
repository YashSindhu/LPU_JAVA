package Abstraction;

class Test extends PracAbs{
	// override
	void add(int a, int b) {
		System.out.println(a+b);
	}
}

abstract class PracAbs {
	
	abstract void add(int a, int b) ;
	void sub(int a, int b) {
		System.out.println(a-b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
