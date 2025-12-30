package Array;

public class ArrayLen {
	public static int lengthArr(int arr[]) {
		return arr.length;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = new int[4];
		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		arr[3] = 3;
		System.out.println("Length of array is: "+lengthArr(arr));
	}

}
