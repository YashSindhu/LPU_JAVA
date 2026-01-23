package Map;

import java.util.*;

// | Map Type          | Order           | Allows Null?                     | Use Case         |
// | ----------------- | --------------- | -------------------------------- | ---------------- |
// | **HashMap**       | No order        | 1 null key, multiple null values | FASTEST          |
// | **LinkedHashMap** | Insertion order | Yes                              | Maintain order   |
// | **TreeMap**       | Sorted by key   | No null key                      | Sorting required |



public class MapExample {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(101, "Yash");
        map.put(102, "Mona");
        map.put(103, "Aman");
        map.put(104, "Aryan");
        map.put(105, "Neha");

        System.out.println(map);

        System.out.println("Get value: " + map.get(102));
        
        System.out.println("Contains key 103? " + map.containsKey(103));

        map.remove(105);

        System.out.println("After removing 105: " + map);
        
        // iterating map
        // using keyset()
        for(Integer k : map.keySet()) {
            System.out.println(k + " → " + map.get(k));
        }
        System.out.println("*************************");
        // using entryset()
        for(Map.Entry<Integer, String> e : map.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
        
        
        // LinkedHashMap => maintains insertion order
        LinkedHashMap<Integer, String> lmap = new LinkedHashMap<>();
        lmap.put(1, "Apple");
        lmap.put(2, "Banana");
        lmap.put(3, "Cherry");

        System.out.println(lmap);
        
        // TreeMap => Sorted by key
        TreeMap<Integer, String> tmap = new TreeMap<>();

        tmap.put(20,"Aman");
        tmap.put(5,"Neha");
        tmap.put(12,"Yash");

        System.out.println(tmap);
    }
}

