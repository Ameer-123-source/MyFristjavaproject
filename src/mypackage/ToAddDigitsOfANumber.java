package mypackage;

import java.util.Scanner;

public class ToAddDigitsOfANumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number for which you want to sum the digits");
		int no=sc.nextInt();
		int sum=0;
		while (no!=0) {
			sum+=no%10;
			no/=10;
		}
		System.out.println("The Sum of digits of a number are "+ sum);

	}

}
