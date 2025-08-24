package Pratical;

public class Merge {
	static void msort(int arr[],int l,int mid,int r) { // to compare and merge 
		int le=mid-l+r; // length of left array
		int ri=r-mid;  // length of right array
		int larr[]=new int[le];
		int rarr[]=new int[ri];
		for(int i=0;i<le;++i) { // insert values for left array 
			larr[i]=arr[l+i];
		}
		for(int j=0;j<ri;++j) {  // insert the values for rigth array
			rarr[j]=arr[mid+1+j];
		}
		// comparision part
		int i=0,j=0,k=l;
		while(i<le && j<ri) {
			if(arr[i]<=arr[j]) { // left array
				arr[k]=larr[i];
				i++;
			}else {
				arr[k]=rarr[j];  // right array
				j++;
			}
			k++;	
		}
		while(i<le) {
			arr[k]=larr[i];
			i++;
			k++;
		}
		while(j<ri) {
			arr[k]=rarr[j];
			j++;
			k++;
		}
	}
	static void split(int arr[],int le,int ri) { // splitting the array untill reaches the single eleement
//		int l=le,r=ri;
		if(le<ri) {
			int mid=(le+ri)/2;
			split(arr,le,mid);
			split(arr,mid+1,ri);
			msort(arr,le,mid,ri);// after split i used the call the merge
		}
	}
	public static void main(String[] args) {
		int arr[]= {12,34,4,5,6,45,89,100};
		split(arr,0,arr.length-1);
		for(int val:arr) {
			System.out.println(val+" ");
		}
		

	}

}
