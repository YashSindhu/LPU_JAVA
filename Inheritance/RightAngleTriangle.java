package Inheritance;

public class RightAngleTriangle extends Triangle{
	RightAngleTriangle(int base,int height){
		super(base, height);
        this.type = "Right Angle Triangle";
	}
	
	void displayDetails() {
        System.out.println("Type: " + type);
        System.out.println("Base: " + base);
        System.out.println("Height: " + height);
        displayArea();
    }
	
	public static void main(String[] args) {
        RightAngleTriangle rt = new RightAngleTriangle(10, 5);
        rt.displayDetails();
    }
}
