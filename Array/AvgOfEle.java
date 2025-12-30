package Array;

public class AvgOfEle {
	
	public static double avgEle(int arr[]) {
		int sum = SumOfArray.arrSum(arr);
		return (sum / arr.length);
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		System.out.println("Average of the array is: "+avgEle(arr));
	}

}
