package mypackage;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number you want to check wheather it is a palandrome");
		int OriginalNumber=sc.nextInt();
		int Copynumber=OriginalNumber;
		int rev=0;
		while (OriginalNumber!=0) {
			
			rev=rev*10+OriginalNumber%10;
			OriginalNumber=OriginalNumber/10;
			
		}
		if (rev==Copynumber) {
			System.out.println("The number is a palandrome");
			
		}
		else {
			System.out.println("The Number is not a Palandrome");
		}

	}

}
