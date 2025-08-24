	package Pratical;
	import java.util.Arrays;
	public class MergeSort {
			static void merge(int arr[],int le ,int mid,int ri) { 
				int l=mid-le+1; // length of left
				int r=ri-mid; // length of right
				int larr[]=new int[l];
				int rarr[]=new int[r];
				for(int i=0;i<l;++i) {
					larr[i]=arr[le+i];  // inserting
				}
				for(int j=0;j<r;++j) {
					rarr[j]=arr[mid+1+j];
				}
				int i=0,j=0,k=le;
				 // comparing
				while(i<l && j<r) {
					if(larr[i]<=rarr[j]) {
						arr[k]=larr[i];
						i++;
					}else {
						arr[k]=rarr[j];
						j++;
					}
					k++;
				}
				while(i<l) {
					arr[k]=larr[i];
					i++;
					k++;
				}while(j<r) {
					arr[k]=rarr[j];
					j++;
					k++;
				}
			}
			static void split (int arr[],int left,int rigth) { // to split
				if(left<rigth) {
					int mid=(left+rigth)/2;
					split(arr,left,mid);
					split(arr,mid+1,rigth);
					merge(arr,left,mid,rigth);
				}
			}
		public static void main(String[] args) {
			int a[]={10,20,30,60,50,60,0};
			split(a,0,a.length-1);
			for(int val:a) {
				System.out.print(val+" ");
			}
		}
	}
