package mypackage;

import java.util.Scanner;

public class ToFindGreaterThanThreeDigit {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the First Number");
		int a=sc.nextInt();
		System.out.println("Enter the Second Number");
		int b=sc.nextInt();
		System.out.println("Enter the Thrid Number");
		int c=sc.nextInt();
		//finding largert number using ternary operation
		int largest1=a>b?a:b;  // here if a>b is true than it will return a as largest else it will return b
		int largestfinal=c>largest1?c:largest1; // here if c is greater than the largest bwt a and b then c will return else the largest among a and b wil return
		System.out.println(largestfinal+ " is the largest number");

	}

}
