package Pratical;

public class I_Sort {

	public static void main(String[] args) {
		int arr[]= {9,33,4,39,12,8,7,6};
		for(int i=1;i<arr.length;i++) {
			int val=arr[i]; // make a duplicate
			int j=i-1;  // to iterate previous value
			while(j>=0 && arr[j]>val) {
				arr[j+1]=arr[j]; // to swap the value 
				j--; //redue to check about the previous terms 
			}
			arr[j+1]=val;
		}
		
		// to display 
		for(int x:arr) {
			System.out.print(x+" ");
		}
	}

}
