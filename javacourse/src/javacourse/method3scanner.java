package javacourse;

import java.util.Scanner;

public class method3scanner {
	void multi() {
		Scanner object=new Scanner(System.in);
		int a=object.nextInt();
		int b=object.nextInt();
		System.out.println(a*b);
	}

	public static void main(String[] args) {
		method3scanner object=new method3scanner();
		object.multi();

	}

}
