package mypackage;

public class FactorailNumber {

	public static void main(String[] args) {
		int no=5;
		int count=1;
		for (int i = no; i >0; i--) {
			count=no*count;
			
		}
		System.out.println(count);

	}

}
