package Array;

public class EleAtNegIdx {
	public static void oddIdxEle(int arr[]) {
		System.out.println("Elements at odd idx are:-");
		for(int i = 0; i<arr.length;i+=2) {
			System.out.print(arr[i] + " ");	
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		oddIdxEle(arr);

	}

}
