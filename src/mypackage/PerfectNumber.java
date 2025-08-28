package mypackage;

public class PerfectNumber {

	public static void main(String[] args) {
		int no=6;
		int sum=0;
		for (int i = 1; i < no-1; i++) 
		{
			if (no%i==0) 
			{
				sum+=i;
				
			}
			
		}
		if(sum==no) {
			System.out.println("the given number is a perfect number");
		}
		else {
			System.out.println("The Given Number is not a Perfect Number");
		}
	}

}
