package Array;

public class EvenElemets {

	public static void evenNum(int[] arr) {
		for(int i = 0; i<arr.length;i++) {
			if(arr[i] %2 == 0) {
				System.out.print(arr[i] + " ");
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub\
		int arr[] = {1,2,3,4,5};
		System.out.println("Even numbers are:- ");
		evenNum(arr);
	}

}
