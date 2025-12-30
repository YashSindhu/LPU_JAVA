package Array;

public class IdxOfEle {
	
	public static void idxOfEle(int arr[], int num) {
		int idx;
		for(int i = 0;i<arr.length;i++) {
			if(arr[i] == num) {
				idx = i;
				System.out.println(num + " is present at index " + idx);
				return;
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		int num = 2;
		idxOfEle(arr,num);

	}

}
