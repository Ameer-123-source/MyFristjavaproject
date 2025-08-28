package mypackage;

import java.util.Scanner;

public class WaysToReverseNumber {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number");
		int Originalnumber=sc.nextInt();
//		int rev=0;
//		while (Originalnumber!=0) {
//			rev=rev*10+Originalnumber%10;
//			Originalnumber/=10;
//			
//		}
//		System.out.println("The revererse number is "+ rev);
		
		//second method using StringBuffer Class
		
//		StringBuffer Sb=new StringBuffer(String.valueOf(Originalnumber));
//		StringBuffer revno=Sb.reverse();
//		System.out.println(revno);
		
		// 3rd method String Builder
		StringBuilder sbuild = new StringBuilder();
		sbuild.append(Originalnumber);
		StringBuilder revno2= sbuild.reverse();
		System.out.println("The reverse number is "+ revno2);

	}

}
