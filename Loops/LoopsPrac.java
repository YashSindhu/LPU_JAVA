package Loops;
import java.util.*;

public class LoopsPrac {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		// for
		/* for(int i = 0; i <= 4;i++) {
			System.out.print("* ");
		}
		/*
		// while
		/* int i = 0;
		while(i <= 6) {
			System.out.print(i + " ");
			i++;
		}
		*/
		
		// do-while
		System.out.println("Enter your choice: ");
		char ch = sc.next().charAt(0);
		do {
			System.out.println("***************Welcome*****************");
			System.out.println("Enter y to continue.");
			ch = sc.next().charAt(0); 	
		}while(ch == 'y');
		
		
		
		sc.close();
	}

}
