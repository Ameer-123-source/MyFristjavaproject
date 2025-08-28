package mypackage;

public class ToGetTheMiddleNumber {

	public static void main(String[] args) {
		int num = 13945;
		int count = 0, m;
		m = num;
	// to count the length of the number
		while(m > 0) {
			int r = m % 10;
			count++;
			m = m/10;
		}
		System.out.println("the length of the number is "+count);
		
		// to print the last number
		
		for(int i = 0;i < count/2;i++) {
			num /= 10;
		}
		
		System.out.print("The middle number is "+ num % 10);

		
	}
	// no= 1234  i want average of the two number 2+3/2;

}
