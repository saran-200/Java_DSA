package Pratical;

import java.util.Arrays;

public class S_Sort {

	public static void main(String[] args) {
		int ar[]= {12,4,56,32,67,89,1,5};
		System.out.println("Original array:"+Arrays.toString(ar));
		for(int i=0;i<ar.length-1;i++) {
			int min_idx=i;
			for(int j=i+1;j<ar.length;j++) {
				if(ar[j]<ar[min_idx]) {
					min_idx=j;
				}
				
			}
			int temp=ar[i];
			ar[i]=ar[min_idx];
			ar[min_idx]=temp;
		}
		System.out.println(Arrays.toString(ar));
	}

}
