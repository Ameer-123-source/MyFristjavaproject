package mypackage;

public class CountNoOfDuplicateInAGivenArray {

	public static void main(String[] args) 
	{
		int[] arr= {2,3,4,3,2,2};
		int count=0;
		for (int j = 0; j < arr.length; j++) 
		{
			
		for (int i= j; i <arr.length-1; i++) 
		{
			if (arr[j]==arr[i+1]) 
			{
				count+=1;
				break;
				
			}
			
			
		}
		}
		System.out.println("The no of duplicate present = "+count);

	}

}
