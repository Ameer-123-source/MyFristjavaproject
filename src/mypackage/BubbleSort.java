package mypackage;

public class BubbleSort {

	public static void main(String[] args)
	{
		int[] arr= {50,150,10,0,550};
		for (int i = 0; i < arr.length; i++) 
		{
			for (int k = 0; k <arr.length-1; k++) 
			{
				if (arr[k]>arr[k+1]) 
				{
					arr[k+1]=arr[k]+arr[k+1];
					arr[k]=arr[k+1]-arr[k];
					arr[k+1]=arr[k+1]-arr[k];
				
			    }
			
			
			}
			
			}
		for (int j2 = 0; j2 < arr.length; j2++) {
			System.out.println(arr[j2]);
			
		}
	}

}
