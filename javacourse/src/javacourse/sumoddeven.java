package javacourse;
import java.util.Scanner;
public class sumoddeven {

	public static void main(String[] args) {
		Scanner object=new Scanner(System.in);
		System.out.println("enter the number: ");
		int n = object.nextInt();
		int sumOdd=0;
int sumEven =0;
for(int i=1;i<n;i++) {
	if(i%2==0) {
		sumEven+=i;
	}else {
		sumOdd+=1;
	}
}
System.out.println("sumof odd number: " +sumOdd);
System.out.println("sum of even number" +sumEven);
	}

}
