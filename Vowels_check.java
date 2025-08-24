package Pratical;

import java.util.Scanner;

public class Vowels_check {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String str =sc.next();
		char ch=str.charAt(0);
		System.out.println("str value : "+str);
		if(ch=='a'|| ch=='e' || ch=='i'|| ch=='o' || ch=='u'|| 
				ch=='A'|| ch=='E' || ch=='I'|| ch=='O' || ch=='U') {
			System.out.println(" true");
		}else {
			System.out.println(" false");
		}
	}

}
