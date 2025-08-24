package Pratical;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {
		int a[]={10,20,30,10,50,60,0};
		 int n = a.length;
	        for (int i = 0; i < n - 1; i++) {
	            int min_idx = i;
	            for (int j = i + 1; j < n; j++) {
	                if (a[j] < a[min_idx]) {
	                    min_idx = j;
	                }
	            }
	            int temp = a[i];
	            a[i] = a[min_idx];
	            a[min_idx] = temp;           
	        }
		}
		System.out.println(Arrays.toString(a));
	
	}

}
