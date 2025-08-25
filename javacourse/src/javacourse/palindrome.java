package javacourse;
import java.util.Scanner;
public class palindrome {

	public static void main(String[] args) {
		Scanner object=new Scanner(System.in);
		System.out.println("enter the word: ");
		String s1=object.nextLine();
		boolean isPalindrome=true;
		int i=0;
		int l=s1.length()-1;
		while(i<1) {
			if(s1.charAt(i)!=s1.charAt(l)) {
				isPalindrome=false;
				break;
			}
			i++;
			l--;
			
		}if(isPalindrome) {
			System.out.println("palindrome");
		}else {
			System.out.println("not palindrome");
		}
	}

}
