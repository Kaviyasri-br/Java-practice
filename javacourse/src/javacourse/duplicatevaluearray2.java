package javacourse;

import java.util.Arrays;

public class duplicatevaluearray2 {

	public static void main(String[] args) {
		int [] arr= {7,18,7,16,17};
		Arrays.sort(arr);
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]==arr[i+1] ){
				System.out.println(arr[i]+" ");
			}
		}
	}

}
