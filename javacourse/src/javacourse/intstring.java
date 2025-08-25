package javacourse;
import java.util.Scanner;
public class intstring {

	public static void main(String[] args) {
		Scanner object = new Scanner (System.in);
		System.out.print("enter your name:");
		String name= object.nextLine();
		System.out.println("enter your roll number:");
		int roll_num = object.nextInt();
		System.out.println("enter your college:");
		String clg=object.nextLine();
		object.nextLine();
		
	}

}
