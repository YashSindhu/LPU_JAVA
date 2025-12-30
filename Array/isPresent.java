package Array;

public class isPresent {
	
	public static void IsPresent(int arr[], int num) {
		for(int i = 0; i< arr.length; i++) {
			if(arr[i] == num) {
				System.out.println(num+" is present");
				return;
			}
		}
		System.out.println(num+" isn't present");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		int num = 5;
		IsPresent(arr,num);

	}

}
