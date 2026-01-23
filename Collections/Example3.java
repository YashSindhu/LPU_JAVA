package Collections;
import java.util.*;

public class Example3 {
	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(25);
		al.add(22);
//		System.out.println(al);
		
		ArrayList<String> als = new ArrayList<>();
		als.add("Voilet");
		als.add("Indigo");
		als.add("Blue");
		als.add("Green");
		als.add("Yellow");
//		System.out.println(als);
		
		for(int var : al) {
			System.out.println(var);
		}
		
		System.out.println("-------------");
		
		for(String str : als) {
			System.out.print(als.indexOf(str)+" ");
			System.out.println(str);
		}
		
	}
}
