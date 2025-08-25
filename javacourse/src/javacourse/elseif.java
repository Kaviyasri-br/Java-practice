package javacourse;
import java.util.Scanner;
public class elseif {

	public static void main(String[] args) {
		Scanner object= new Scanner(System.in);
		System.out.println("enter mark:");
		int a = object.nextInt();
		if(a>100){
			System.out.println("invalid");
			
		}
		else if (a>=90) {
			System.out.println("grade A");
			
		}else if(a<90 && a>=80) {
			System.out.println("grade B");
		}else if(a<80 && a>=70) {
			System.out.println("grade C");
		}else if(a<70 && a>=60) {
			System.out.println("grade D");
		}else if(a<60 && a>=50) {
			System.out.println("grade E");
		}else if(a<50) {
			System.out.println("fail");
			
		}
	}

}
