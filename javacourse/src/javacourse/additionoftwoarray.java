package javacourse;

public class additionoftwoarray {

	public static void main(String[] args) {
	         int arr1[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};  
	         int arr2[][] = {{9, 8, 7}, {6, 5, 4}, {3, 2, 1}};  

	         int res[][] = new int[arr1.length][arr1[0].length]; 

	         
	         for (int i = 0; i < arr1.length; i++) {
	             for (int j = 0; j < arr1[0].length; j++) {
	                 res[i][j] = arr1[i][j] + arr2[i][j];
	             }
	         }
	         System.out.println("Resulting 2D Array:");
	         for (int i = 0; i < res.length; i++) {
	             for (int j = 0; j < res[i].length; j++) {
	                 System.out.print(res[i][j] + " ");
	             }
	             System.out.println();
	         }
	     }
	

}
