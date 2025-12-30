package Array;

public class FreqOfEle {
	
	public static int freqOfEle(int arr[], int ele) {
		int freq = 0;
		for(int i = 0; i< arr.length;i++) {
			if(arr[i] == ele) {
				freq++;
			}
		}
		return freq;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5,6,1,2,1,1};
		int ele = 1;
		System.out.println("Frequency of "+ele+" is: "+freqOfEle(arr,ele));
	}

}
