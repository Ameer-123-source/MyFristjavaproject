package mypackage;

public class RemoveLastDigitOfNumber {

	public static void main(String[] args) 
	{
		int no=1894;
		while (no!=0) 
		{
			int temp=no%10;
			System.out.println(temp);
			no=no/10;
			
		}

	}

}
