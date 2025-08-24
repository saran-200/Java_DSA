package Pratical;

import java.util.Arrays;

public class LS {

	public static void main(String[] args) {
		int ar[] = {10,20,30,40,23,45,67,89};
		int searchele=40;//
		Arrays.sort(ar); // to helps me to sort the array in a single line 
		int fi=0;
		int la=ar.length-1;
		int mid =(fi+la)/2;//
		if(searchele==ar[mid]) {
			System.out.println("data found");
			return ;
		} // for reducting time complexity 
		while(fi<=la) {
			mid =(fi+la)/2;
			if(searchele==ar[mid]) {
				System.out.println("data found");
				return;
			}else if(ar[mid]>searchele) {
				la=mid-1;
			}else if(ar[mid]<searchele) {
				fi=mid+1;
			}
		}
		System.out.println("Not found");
		
	}

}
