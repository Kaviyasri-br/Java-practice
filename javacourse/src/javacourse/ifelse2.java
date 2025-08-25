package javacourse;
import java.util.Scanner;
public class ifelse2 {

	public static void main(String[] args) {
		Scanner object = new Scanner(System.in);
		System.out.println("enter year: ");
		int year=object.nextInt();
		if((year%4==0)&&((year%400==0)||(year%100!=0))) {
			System.out.println("leap year");
		}else {
			System.out.println("not a leap year");
		}
			
		

	}

}
