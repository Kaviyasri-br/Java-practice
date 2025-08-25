package javacourse;

import java.util.Scanner;

public class primenumber {

	public static void main(String[] args) {
		Scanner object=new Scanner(System.in);
		System.out.println("enter the number:");
		int n=object.nextInt();	
		boolean isPrime=true;
		if(n<=1) {
			isPrime=false;
			
		}else {
			for(int i=2; i<=n; i++) {
				if(n%2==0) {
					isPrime=false;
					break;
				}
			}
		}
		if(isPrime==true) {
			System.out.println("prime number");
		}else {
			System.out.println("not a prime number");
		}
	}

}
