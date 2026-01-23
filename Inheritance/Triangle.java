package Inheritance;

public class Triangle extends Shape{
	int base;
	int height;
	Triangle(int base, int height){
		super("Triangle");
		this.base = base;
		this.height = height;
	}
	
	void displayArea() {
		System.out.println("Area: "+(0.5)*base*height);
	}
}