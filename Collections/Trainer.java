package Collections;
//import java.util.*;

class Trainer{
	int tid;
	String tname;
	String sub;
	
	Trainer(int tid, String tname, String sub){
		this.tid = tid;
		this.tname = tname;
		this.sub = sub;
	}
	
	@Override
	public String toString() {
		return tid + " , "+tname+" , "+sub;
	}
}



