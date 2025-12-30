package Array;

public class ZerosAtEnd {
	
	public static void zerosAtEnd(int arr[]) {
		int temp[] = new int[arr.length];
		int idx = 0;
		for(int i = 0; i<arr.length;i++) {
			if(arr[i] != 0){
				temp[idx++] = arr[i];
			}
		}
		ArrayPrac.printArr(temp);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {0,1,0,2,0,3};
		zerosAtEnd(arr);

	}

}
