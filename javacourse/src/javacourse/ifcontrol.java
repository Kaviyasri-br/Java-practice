package javacourse;
import java.util.Scanner;
public class ifcontrol {

	public static void main(String[] args) {
		Scanner object= new Scanner(System.in);
		System.out.println("enter a:");
		int a = object.nextInt();
		System.out.println("enter b:");
		int b = object.nextInt();
		if (a>b) {
			System.out.println("a is greater");
		}
	}

}
