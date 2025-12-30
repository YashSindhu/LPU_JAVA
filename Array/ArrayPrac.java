package Array;
import java.util.*;

public class ArrayPrac {
	
	public static void printArr(int[] arr) {
		System.out.println("Elements are: ");
		for(int i = 0; i< arr.length; i++) {
			System.out.print(arr[i] +" ");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[6];
		System.out.println("Enter elements in array: ");
		for(int i = 0; i<arr.length; i++) {
			System.out.print("Enter element "+(i+1)+": ");
			arr[i] = sc.nextInt();
		}
		printArr(arr);
		
		sc.close();
		
	}

}
