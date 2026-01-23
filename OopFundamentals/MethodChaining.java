package OopFundamentals;

import java.lang.reflect.Method;

public class MethodChaining {
	private String marker;
	private int age;
	private String color;
	
	public MethodChaining setMarker(String marker) {
		this.marker = marker;
		return this;
	}
	
	public MethodChaining setAge(int age) {
		this.age = age;
		return this;
	}
	
	public MethodChaining setColor(String color) {
		this.color = color;
		return this;
	}
	
	public int getAge() {
		return age;
	}
	public String getColor()
	{
		return color;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodChaining m = new MethodChaining();
		m.setMarker("Camlin").setAge(21).setColor("Black");
		
		System.out.println(m.getAge());
        System.out.println(m.getColor());
	}

}
