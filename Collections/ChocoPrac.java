package Collections;
import java.util.*;

class Chocolate implements Comparable<Chocolate>{
	int cid;
	String cname;
	double price;
	
	Chocolate(int cid, String cname, double price){
		this.cid = cid;
		this.cname = cname;
		this.price = price;
	}
	
	@Override
	public String toString() {
		return "Cid = "+cid+" Name = "+cname+ " Price = "+price;
	}
	
	@Override
	public int compareTo(Chocolate c) {
		return this.cid-c.cid;
	}
}


public class ChocoPrac {
	public static void main(String[] args) {
		ArrayList<Chocolate> al = new ArrayList<>();
		al.add(new Chocolate(102,"5-Star",20));
		al.add(new Chocolate(101,"Kit-Kat",35));
		al.add(new Chocolate(103,"Munch",20));
		al.add(new Chocolate(104,"Silk",50));
		al.add(new Chocolate(105,"Fuse",40));
		System.out.println(al);
		System.out.println();
		for(Chocolate c : al) {
			System.out.println(c.cid+" "+c.cname+" "+c.price);
		}
		System.out.println();
		System.out.println("After sorting ------------------");
		System.out.println();
		Collections.sort(al);
		for(Chocolate c : al) {
			System.out.println(c.cid+" "+c.cname+" "+c.price);
		}
		
		// Comparable
		// Comparator
		// these are interfaces used to sort custom type like here chocolate.
		
		ArrayList a = new ArrayList();
		a.add(10);
		a.add(30);
		a.add(25);
		Collections.sort(a);
//		System.out.println(a);
		
		
	}
}
