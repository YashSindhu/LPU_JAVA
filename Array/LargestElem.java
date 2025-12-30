package Array;
// import java.util.*; 

public class LargestElem {
	
	public static int maxEle(int[] arr) {
		int mx = arr[0];
		for(int i = 1; i < arr.length;i++) {
			if(arr[i] > mx) {
				mx = arr[i];
			}
		}
		return mx;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		System.out.println("Max element is: "+maxEle(arr));

	}

}
