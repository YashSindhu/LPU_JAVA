package Vectors;
import java.util.*;

public class Example {
	public static void main(String[] args) {
		
		// vector(); => initial capacity -> 10, if it increases vector gets doubled.
		// vector(int capacity); => we can give our own.
		// vector(int cap, incremental cap) => vector(10,3)->when size increase then new cap -> initial cap + incremental cap.
		

        // Creating a Vector
        Vector<Integer> v = new Vector<>();
        v.add(10);
        v.add(20);
        v.add(30);
        v.add(40);
        v.add(1, 50);     // add at index

        // Initial vector
        System.out.println("Initial Vector: " + v);

        // Vector methods
        System.out.println("Element at index 2: " + v.get(2));
        System.out.println("Size before removing: " + v.size());
        v.remove(3);
        System.out.println("Size after removing: " + v.size());
        System.out.println("Vector after removing index 3: " + v);

        // Additional Methods
        v.addElement(50);
        System.out.println("After addElement(): " + v);

        System.out.println("First element: " + v.firstElement());
        System.out.println("Last element: " + v.lastElement());
        
        // Removing elements
        v.remove(2);      // remove by index
        v.removeElement(10); // remove by value
//       v.clear();        // remove all
        
        // Updating
        v.set(1, 200);
        
        // Traversing a Vector
        System.out.println("---------------------");

        System.out.print("Using for-each loop: ");
        for (int i : v) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("---------------------");

        System.out.print("Using Iterator: ");
        Iterator<Integer> it = v.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        System.out.println("---------------------");

        System.out.print("Using ListIterator (forward): ");
        ListIterator<Integer> li = v.listIterator();
        while (li.hasNext()) {
            System.out.print(li.next() + " ");
        }
        System.out.println();

        System.out.print("Using ListIterator (backward): ");
        while (li.hasPrevious()) {
            System.out.print(li.previous() + " ");
        }
    }
}
