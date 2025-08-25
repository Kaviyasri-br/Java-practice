package javacourse;
import java.util.Scanner;

public class FibonacciSeries {

    public static void main(String[] args) {
        Scanner object = new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        int n = object.nextInt();

        int a= 0, b= 1;

        System.out.print("Fibonacci Series: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }

        object.close();
    }
}
