package Sets;
import java.util.*;

// | Set Type          | Order                     | Allows Null?   | Sorted? | Performance |
// | ----------------- | ------------------------- | -------------- | ------- | ----------- |
// | **HashSet**       | No order                  | 1 null allowed | No      | Fastest     |
// | **LinkedHashSet** | Maintains insertion order | 1 null         | No      | Medium      |
// | **TreeSet**       | Sorted ascending          | No null        | Yes     | Slowest     |


public class Example {
	public static void main(String[] args) {

        // ----------------- HashSet -----------------
        HashSet<Integer> hs = new HashSet<>();
        hs.add(10);
        hs.add(20);
        hs.add(10);  // ignored
        hs.add(55);
        hs.add(35);
//      hs.remove(20);
        hs.contains(10);
        hs.size();
//      hs.clear();

        System.out.println("HashSet (unordered, unique): " + hs);

        // ----------------- LinkedHashSet -----------------
        // Maintains insertion order
        LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
        lhs.add(20);
        lhs.add(10);
        lhs.add(50);
        lhs.add(30);
        lhs.add(10); // duplicate ignored

        System.out.println("LinkedHashSet (insertion order): " + lhs);

        // ----------------- TreeSet -----------------
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(20);
        ts.add(10);
        ts.add(50);
        ts.add(30);
        ts.add(10); // duplicate ignored

        System.out.println("TreeSet (sorted): " + ts);

        // Traversing Sets
        System.out.println("----------------------");

        System.out.print("Using Iterator (HashSet): ");
        Iterator<Integer> it = hs.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        System.out.println("----------------------");

        // TreeSet Extra Methods
        System.out.println("First: " + ts.first());
        System.out.println("Last: " + ts.last());
        System.out.println("Higher than 20: " + ts.higher(20));
        System.out.println("Lower than 20: " + ts.lower(20));
    }
}
