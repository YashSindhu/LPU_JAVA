package Array;

public class RepNegNum {
	public static void replaceNegNum(int arr[]) {
		for(int i = 0 ; i < arr.length; i++) {
			if(arr[i] < 0) {
				arr[i] = 0;
			}
		}
		
		ArrayPrac.printArr(arr);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {-1,-2,-3, 1,2,3};
		replaceNegNum(arr);
	}

}
