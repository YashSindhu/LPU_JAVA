package OopFundamentals;

public class Studentt {
	int sid;
	String name;
	Studentt(int sid, String name){
		this.sid = sid;
		this.name = name;
	}
	
	public static void main(String[] args) {
		Studentt s = new Studentt(101,"Dingaa");
		accept(s);
	}
	
	public static void accept(Studentt s1) {
		System.out.println(s1.sid);
		System.out.println(s1.name);
	}
}
