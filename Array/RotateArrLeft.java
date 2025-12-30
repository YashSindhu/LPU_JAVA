package Array;

public class RotateArrLeft {
	
	public static void rotateArrLeft(int arr[]) {
		System.out.println("Array before rotation:- ");
		ArrayPrac.printArr(arr);
		int first = arr[0];

        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }

        arr[arr.length - 1] = first;
		System.out.println("Array after rotation:- ");
		ArrayPrac.printArr(arr);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		rotateArrLeft(arr);
	}

}
