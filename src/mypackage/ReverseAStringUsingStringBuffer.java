package mypackage;

public class ReverseAStringUsingStringBuffer {

	public static void main(String[] args) {
		String s="HEXAVIEW";
		StringBuffer revString=new StringBuffer(s);
		StringBuffer finalReverse=revString.reverse();
		System.out.println(finalReverse);

	}

}
