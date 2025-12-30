package OopFundamentals;

public class EmpSal {
	private int sal;
	void setSal(int sal) {
		if(sal > 0) {
			this.sal = sal;
		}else {
			System.out.println("Invalid");
		}
	}
	int getSal() {
		return sal;
	}
}
