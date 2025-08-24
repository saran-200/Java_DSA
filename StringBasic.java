package Pratical;
import java.util.*;
public class StringBasic {

	public static void main(String[] q) {
		Scanner sc = new Scanner(System.in);
//		int n =sc.nextInt(); // input  
//		int arr[][]= {{1,2,3,4},{4,5,6,5},{7,8,9,5}};
		int arr[][]=new int[3][]; // row size
		arr[0]=new int[2]; 
		arr[1]=new int[3];
		arr[2]=new int[4];
		for(int i=0;i<arr.length;i++) { 
			for(int j=0;j<arr[i].length;j++) { 
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<arr.length;i++) { 
			for(int j=0;j<arr[i].length;j++) { 
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
//		System.out.println(arr[2].length);
		
		
	}

}
