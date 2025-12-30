package Array;

public class SumEvenOdd {
	
	public static void sumEvenOdd(int[] arr) {
		int evsum = 0;
		int oddsum = 0;
		for(int i = 0; i<arr.length;i++) {
			if(arr[i]%2 == 0) {
				evsum += arr[i];
			}else if(arr[i] %2 != 0) {
				oddsum += arr[i];
			}
		}
		System.out.println("Sum of even elements are: "+evsum+" and odd elements are: "+oddsum );
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		sumEvenOdd(arr);

	}

}
