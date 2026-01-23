package Sets;
import java.util.*;

class Biryanii {
	int bid;
	String bType;
	int bPrice;
	Biryanii(int bid, String bType, int bPrice){
		this.bid = bid;
		this.bType = bType;
		this.bPrice = bPrice;
	}
	
	@Override
	public String toString() {
		return bid +" "+bType+" "+bPrice;
	}
}


class BiryaniComparator implements Comparator<Biryanii> {

    @Override
    public int compare(Biryanii b1, Biryanii b2) {

        // 1️. First compare by price
        if (b1.bPrice != b2.bPrice) {
            return b1.bPrice - b2.bPrice;
        }

        // 2️. If price same → compare by type
        return b1.bType.compareTo(b2.bType);
    }
}

class SortById implements Comparator<Biryanii>{
	@Override
	public int compare(Biryanii b1, Biryanii b2) {
		return b1.bid - b2.bid;
	}
}

public class Biryani {
    public static void main(String[] args) {

//        TreeSet<Biryanii> set = new TreeSet<>(new BiryaniComparator());
    	
    	TreeSet<Biryanii> before = new TreeSet<>(new SortById());

        before.add(new Biryanii(104, "Hyderabadi", 250));
        before.add(new Biryanii(102, "Lucknowi", 200));
        before.add(new Biryanii(103, "Kolkata", 200));
        before.add(new Biryanii(101, "Ambur", 300));

        System.out.println("Before sorting (by ID):");
        for (Biryanii b : before) {
            System.out.println(b);
        }

        TreeSet<Biryanii> after = new TreeSet<>(new BiryaniComparator());
        after.addAll(before);

        System.out.println("\nAfter sorting (by Price & Type):");
        for (Biryanii b : after) {
            System.out.println(b);
        }
      
    }
}

