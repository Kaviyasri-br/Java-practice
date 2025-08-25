package javacourse;
import java.util.Scanner;
public class operators {

	public static void main(String[] args) {
		Scanner object = new Scanner (System.in);
		System.out.print("enter the value of A:");
		int a = object.nextInt();
		System.out.print("enter the value of B:");
		int b = object.nextInt();
		System.out.println("arithmatic operation");
		System.out.println("addition:" +(a+b));
		System.out.println("subraction:" +(a-b));
		System.out.println("multiplication:" +(a*b));
		System.out.println("division:" +(a/b));
		System.out.println("modulus:" +(a%b));
		System.out.println("logical operation");
		System.out.println("and:"+(a>b && a<b));
		System.out.println("or:" +(a>b || a<b));

	}

}
