package Array;

public class RotateArrRight {
	
	public static void rotateArrRight(int arr[]) {
		System.out.println("Array before rotation:- ");
		ArrayPrac.printArr(arr);
		int last = arr[arr.length - 1];

	    for (int i = arr.length - 1; i > 0; i--) {
	        arr[i] = arr[i - 1];
	    }

	    arr[0] = last;
		System.out.println("Array after rotation:- ");
		ArrayPrac.printArr(arr);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		rotateArrRight(arr);

	}

}
