package javacourse;

public class reversestring {

	public static void main(String[] args) {
		String s=" java is programming language";
		String rev="";
		String[]s1=s.split(" ");
		for(String s2:s1) {
			for(int i=s2.length()-1;i>=0;i--) {
				rev+=s2.charAt(i);
			}rev+=" ";
		}System.out.println("reverse string: "+rev);
	}

}
