package javacourse;
import java.util.Scanner;
public class twodarray {

	public static void main(String[] args) {
		Scanner ogject=new Scanner(System.in);
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[0].length;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}
