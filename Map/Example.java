package Map;
import java.util.*;

public class Example {
	public static void main(String[] args) {
		HashMap map = new HashMap();
		map.put(101, "Yash");
		map.put(102, "Aman");
		map.put(103, "Mona");
		map.put(104, "Aryan");
		map.replace(104, "Aryan Chahar");
		
		System.out.println(map.values());
		
		HashMap<Integer, String> hm = new HashMap<>();
		hm.put(null, null);
		hm.put(102, null);
		hm.remove(null);
		System.out.println(hm);
		System.out.println(hm.size());
		
		var hm1 = new HashMap<Integer, String>(); // we can also declare like this
		
		TreeMap<String, String> capitalCities = new TreeMap<>();
	    capitalCities.put("England", "London");
	    capitalCities.put("India", "New Dehli");
	    capitalCities.put("Austria", "Wien");
	    capitalCities.put("Norway", "Oslo");
	    capitalCities.put("Norway", "Oslo"); // Duplicate
	    capitalCities.put("USA", "Washington DC");

	    System.out.println(capitalCities);
	    System.out.println(capitalCities.get("England"));


	}
}
