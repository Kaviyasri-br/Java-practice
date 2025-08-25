package javacourse;

import java.util.Scanner;

public class userinputarray {

	public static void main(String[] args) {
		Scanner object = new Scanner(System.in);
		int arr[]=new int[5];
		System.out.print("enter the input: ");
		for(int i=0;i<arr.length;i++) {
			arr[i]=object.nextInt();
			
		}System.out.println("the array is");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		
	}

}
