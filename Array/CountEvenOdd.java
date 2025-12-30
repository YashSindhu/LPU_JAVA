package Array;

public class CountEvenOdd {
	
	public static void countEvenOdd(int arr[]) {
		int ev = 0;
		int od = 0;
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] %2 == 0) {
				ev++;
			}else if(arr[i] %2 != 0) {
				od++;
			}
		}
		System.out.println("Even elements are: "+ev+" and odd are: "+od);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		countEvenOdd(arr);

	}

}
