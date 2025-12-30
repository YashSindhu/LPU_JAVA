package Loops;
import java.util.*;

public class LoopsPrac1 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter starting char: ");
		char str = sc.next().charAt(0);
		System.out.println("Enter ending char: ");
		char end = sc.next().charAt(0);
		
		for(char ch = str;ch <= end;ch++) {
			if((int)ch % 2 == 0) {
				System.out.println(ch +" -> " + (int)ch);
			}
		}
		
		sc.close();
	}
}
