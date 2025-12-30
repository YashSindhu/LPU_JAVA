package operator;

public class OpPrac3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean physicallyChallenged = false;
		int attendance = 55;
        int examTime = 180;

        boolean extra = physicallyChallenged || attendance < 60;

        examTime += extra ? 30 : 0;

        System.out.println("Exam Time: " + examTime + " minutes");
        

	}

}
