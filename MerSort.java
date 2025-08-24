package Pratical;
import java.util.Arrays;
public class MerSort {
	public static void merge(int[] leftarray,int []rightarray,int arr[]) {
		int lsize=arr.length/2;
		int rsize=arr.length-lsize;
		int i=0,le=0,ri=0;// i - original arr , l,r - left and right arr
		while(le<lsize && ri<rsize) {
			if(leftarray[le]<rightarray[ri]) {
				arr[i]=leftarray[le];
				i++;
				le++;
			}else {
				arr[i]=rightarray[ri];
				i++;
				ri++;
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
	private static void split(int[] arr) {
		int lenght =arr.length;
		if(lenght<=1) return ; // Base case
		int mid= lenght/2;
		int[] leftarray = new int [mid]; 
		int[] rightarray = new int [lenght-mid];
		int j=0;
		for(int i=0;i<lenght;i++) {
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
	public static void main(String[] args) {
		int arr[]={10,20,30,60,50,60,0};
		split(arr);
		System.out.println(Arrays.toString(arr));
	}
}
