package Pratical;

import java.util.Arrays;
import java.util.*;
public class Bsort {
	public static void main(String[] args) {
		int arr[]= {30,20,43,53,1,90,25,3};
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-1-i;j++) {
				if(arr[j]>arr[j+1]) {
					int temp =arr[j+1];
					arr[j+1]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
		
	}

}
