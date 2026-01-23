package HasRelationPrac;

public class Car {
	private String model;
	private Engine engine;
	
	public Car(String model, String engine) {
		this.model = model;
		this.engine = new Engine(engine);
	}
	
	public String getModel() {
		return model;
	}
	
	public Engine getEngine() {
	    return engine;
	}
	
	public static void main(String[] args) {
		Car c1 = new Car("BMW","V8");
		System.out.println(c1.getModel());
		System.out.println(c1.getEngine().getType());
	}
	
}
