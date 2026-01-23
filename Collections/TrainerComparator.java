package Collections;
import java.util.*;

public class TrainerComparator implements Comparator<Trainer>{
	// override compare
	public int compare(Trainer t1, Trainer t2) {
		// First compare by ID
        if (t1.tid != t2.tid) {
            return t1.tid - t2.tid;
        }

        // If IDs are same → compare by name
        return t1.tname.compareTo(t2.tname);
	}
}
