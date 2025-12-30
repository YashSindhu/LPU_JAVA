package operator;

public class OpPrac6 {
	public static void main(String args[]) {
		int score = 120;
		boolean completed = true;
		boolean cheat = false;
		boolean bonus = (score > 10 && completed && !cheat);
		
		score += bonus ? 50 : 0;
		System.out.println("Final score: " + score);
	}
}
