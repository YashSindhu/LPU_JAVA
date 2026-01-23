package Sets;
import java.util.*;

class Teacher{
	int tid;
	String tName;
	Teacher(int tid, String tName ){
		this.tid = tid;
		this.tName = tName;
	}
	
	public String toString() {
		return tid+ " "+tName;
	}
}

class SortByName implements Comparator<Teacher> {
    public int compare(Teacher t1, Teacher t2) {
        return t1.tName.compareTo(t2.tName);
    }
}

public class Teachers {
	public static void main(String[] args) {
		LinkedHashSet<Teacher> t = new LinkedHashSet<>();
		t.add(new Teacher(101,"Aman"));
		t.add(new Teacher(102, "Yash"));
		t.add(new Teacher(103, "Aryan"));
	
		// Convert set -> list (We cannt sort the set so we convert it)
		List<Teacher> list = new ArrayList<>(t);
		
		Collections.sort(list,new SortByName());
		
		for (Teacher te : list) {
            System.out.println(te);
        }
		
		
	}
}
