package NonPrimitiveTypeCasting;

public class Main {
public static void main(String[] args) {
	Dog d = new Dog();
	Animal a = d;
	if(a instanceof Cat) {;
	Cat c = (Cat)a;
	c.meow();
	}
	else {
		Dog d1 = (Dog)a ;
		d1.bark();
	}
}
}
