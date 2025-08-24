package Pratical;

import java.util.Arrays;

public class M_Sort {

	public static void main(String[] args) {
		int arr[]= {93,12,67,44,30,93,21,03};
		System.out.println("before sorting: "+Arrays.toString(arr));
		split(arr);
		System.out.println("After sorting: "+Arrays.toString(arr));

	}

	private static void split(int[] arr) {
		int len=arr.length;
		if(len<=1) return;
		int mid =len/2;
		int leftarray[] =new int[mid];
		int rightarray[] = new int[len-mid];
		int j=0;
		for(int i=0;i<len;i++) {
			if(i<mid) {
				leftarray[i]=arr[i];
			}else {
				rightarray[j]=arr[i];
				j++;
			}
		}
		split(leftarray);
		split(rightarray);
		merge(leftarray,rightarray,arr);
	}

	private static void merge(int[] leftarray, int[] rightarray, int[] arr) {
		int lsize=arr.length/2;
		int rsize=arr.length-lsize;
		int i=0,le=0,ri=0; //i-arr le and ri left and right array 
		while(le<lsize && ri<rsize) {
			if(leftarray[le]<rightarray[ri]) {
				arr[i]=leftarray[le];
				i++;
				le++;
			}else {
				arr[i]=rightarray[ri];
				i++;ri++;
			}
		}
		while(le<lsize) {
			arr[i]=leftarray[le];
			i++;
			le++;
		}
		while(ri<rsize) {
			arr[i]=rightarray[ri];
			i++;
			ri++;
		}
	}
	
}

