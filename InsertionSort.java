package Pratical;

import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {
		int a[]={10,20,30,10,50,60,0};
		
		for(int i=1;i<a.length;i++) {
			int val = a[i];
			int j=i-1;
			while(j>=0 && a[j]>val) {
				a[j+1]=a[j];
				j--;
			}
			a[j+1]=val;
		}
		System.out.println(Arrays.toString(a));
	}

}
