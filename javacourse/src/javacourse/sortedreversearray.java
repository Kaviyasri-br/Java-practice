package javacourse;
import java.util.Scanner;
import java.util.Arrays;

public class sortedreversearray {

	public static void main(String[] args) {
		Scanner object=new Scanner(System.in);
		int arr[]=new int[5];
		System.out.println("enter the input: ");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=object.nextInt();
		}
System.out.println("sorted array: ");
Arrays.sort(arr);
for(int i=0;i<arr.length;i++) {
	System.out.println(arr[i]+" ");
}
System.out.println();
System.out.println("reverse array: ");
for(int i=arr.length-1;i>=0;i--) {
	System.out.println(arr[i]+ " ");
}
	}}
