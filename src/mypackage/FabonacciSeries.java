package mypackage;

public class FabonacciSeries {

	public static void main(String[] args) {
		System.out.println("The Fibonacci series are as follows");
		int fib1=0;
		int fib2=1;
		System.out.print(fib1+" "+fib2+" ");
		//System.out.print(b+" ");
		for (int i = 1; i <=10 ; i++) {
			int fib3=fib2+fib1;
			System.out.print(fib3+" ");
			fib1=fib2;
			fib2=fib3;
			
		}

	}

}
