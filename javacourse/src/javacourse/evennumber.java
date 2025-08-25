package javacourse;

import java.util.Scanner;

public class evennumber {

	public static void main(String[] args) {
		Scanner object=new Scanner(System.in);
		System.out.println("enter the number: ");
		int n=object.nextInt();
		for(int i=0; i<=n; i+=2) {
			System.out.println(i+ "  ");		}
	}

}
