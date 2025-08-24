package Pratical;
import java.util.*;
public class BinarySearch {
	
	public static void main(String[] ag) {
		int arr[]= {10,20,30,40,50,60,70};
		int key = 50;
		int f=0,l=arr.length-1;
		while(f<=l) {
			int mid =(f+l)/2;
			if(arr[mid]==key) {
				System.out.println(mid+" ");
				break;
			}else if(arr[f]<key) {
				f=mid+1;
			}else if(arr[mid]>key) {
				l=mid-1;
			}
		}
	}
}
