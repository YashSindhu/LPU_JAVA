package Collections;
import java.util.*;

public class TrainerDriver {
	public static void main(String[] args) {
		ArrayList<Trainer> a = new ArrayList<>();
		a.add(new Trainer(404,"Harika","Java"));
		a.add(new Trainer(414,"Kavya","SQL"));
		a.add(new Trainer(414,"Amruta","Selenium"));
		a.add(new Trainer(401,"Shraddha","J2EE"));
		System.out.println("******Before sorting: ");
		for(Trainer t: a) {
			System.out.println(t);
		}
		System.out.println("*******After sorting with id: ");
		Collections.sort(a,new TrainerComparator());
		for(Trainer t: a) {
			System.out.println(t);
		}
		System.out.println("*******After sorting with Name: ");
		Collections.sort(a,new SortByName());
		for(Trainer t: a) {
			System.out.println(t);
		}

	}
}
