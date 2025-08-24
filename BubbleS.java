package Pratical;

import java.util.Arrays;

public class BubbleS {

	public static void main(String[] args) {
		int arr[]= {28,11,29,4,33,9,24,14,55};
		System.out.println("Before sorting");
		for(int val:arr) {
			System.out.print(val+" ");
		}
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-1-i;j++) {
				if(arr[j]>arr[j+1]) {
					int temp =arr[j+1];
					arr[j+1]=arr[j];
					arr[j]=temp;
//					System.out.println(Arrays.toString(arr));
				}
			}
		}
		System.out.println();
		System.out.println("After sorting");
		for(int val:arr) {
			System.out.print(val+" ");
		}

		
	}

}
