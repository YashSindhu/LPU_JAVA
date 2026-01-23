package HasRelationPrac;

public class Engine {
	private String type;
	public Engine(String type) {
		this.type = type;
		System.out.println("Engine created: "+type);
	}
	
	public String getType() {
		return type;
	}
	
}
