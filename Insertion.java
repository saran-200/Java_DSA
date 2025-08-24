package Pratical;

public class Insertion {
	static void sorting(int arr[]) {
		for(int i=1;i<arr.length;i++) {
			int temp =arr[i]; // clear and make a copy  
			int j=i-1; // to check the previoue values
			while(j>=0 && arr[j]>temp) { 
				arr[j+1]=arr[j];
				j--;
			}// 
			arr[j+1]=temp;
		}
	}
	public static void main(String[] args) {
		int arr[]= {12,3,4,5,67,89,10};
		sorting(arr);
		for(int val : arr) {
			System.out.print(val+" ");
		}

	}

}
