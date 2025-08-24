package Pratical;

public class Search {
	
		public static boolean linearSearch(int [] arr) {
		int find = 1;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==find) {
				return true;
			}
		}
		return false;
	}
		public static boolean binarySearch(int key , int[]arr) {
			int fir =0,las=arr.length-1;
			while(fir<=las) {
				int mid = (fir+las)/2;
				if(arr[mid]==key) {
					return true;
				}else if(arr[mid]<key) {
					fir=mid+1;
				}else {
					las=mid-1;
				}
			}
			return false;
		}
	public static void main(String[] args) {
		int arr [] = {7,10,18,96,100,108,110,111,120};
		int find=68;
		System.out.println(binarySearch(find,arr));
//		System.out.println(linearSearch(arr));
	}

}
