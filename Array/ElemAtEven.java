package Array;

public class ElemAtEven {
	public static void evenIdxEle(int arr[]) {
		System.out.println("Elements at even idx are:-");
		for(int i = 1; i<arr.length;i+=2) {
			System.out.print(arr[i] + " ");	
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		evenIdxEle(arr);

	}

}
