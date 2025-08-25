package javacourse;

public class addvalueinarray {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int value=0;
		int newarr[]=new int[arr.length+1];
		newarr[0]=0;
		for(int i=0;i<arr.length;i++) {
			newarr[i+1]=arr[i];
			
		}
		System.out.println("insert at begining");
		for(int i=0;i<newarr.length;i++) {
			System.out.print(newarr[i]+" ");
		}
		
	}

}
