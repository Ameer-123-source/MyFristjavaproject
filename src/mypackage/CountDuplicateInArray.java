package mypackage;

public class CountDuplicateInArray {

	public static void main(String[] args) {
		int[] dup= {3,9,6,3,3,6,9};
		int count=0;
		for (int i = 0; i < dup.length; i++) {
			for (int j = 0; j < dup.length-1; j++) {
				if(dup[j]!=dup[j+1])
				{

					dup[j+1]=dup[j]+dup[j+1];
					dup[j]=dup[j+1]-dup[j];
					dup[j+1]=dup[j+1]-dup[j];
					
				}
				if(dup[j]==dup[j+1]) {
					count++;
				}
				
			}	
			
		}
		System.out.println("The Duplicate in the Arrays are"+" "+ count/2);
	}

}
