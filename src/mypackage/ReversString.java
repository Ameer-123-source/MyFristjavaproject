package mypackage;

public class ReversString {

	public static void main(String[] args) {
		String s="AMEER SOHAIL JAVOOR";
		String Rev="";
		for (int i = s.length()-1; i >=0; i--) {
			Rev+=s.charAt(i);
			
		}
		System.out.println(Rev);

	}

}
