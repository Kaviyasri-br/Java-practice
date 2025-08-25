package javacourse;

import java.util.Scanner;

public class ifelse {

	public static void main(String[] args) {
		Scanner object= new Scanner(System.in);
		System.out.println("enter alphabet:");
		char a = object.next().charAt(0);
		if(a=='a' || a=='e' || a=='i' || a=='o' || a=='u' ) {
			System.out.println("vovel");
		}else {
			System.out.println("consonant");
		}
	}

}
