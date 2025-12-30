package Array;

public class SmallestEle {
	
	public static int minEle(int arr[]) {
		int mn = arr[0];
		for(int i = 1; i< arr.length; i++) {
			if(arr[i] < mn) {
				mn = arr[i];
			}
		}
		return mn;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		System.out.println("Smalles element is: "+minEle(arr));
	}

}
