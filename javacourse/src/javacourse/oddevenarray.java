package javacourse;

public class oddevenarray {

	public static void main(String[] args) {
		int[] arr= {2,45,68,3,5,66};
		System.out.println("even numbers in array");
		for(int i=1;i<arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.println(arr[i]);
			}
		}System.out.println("odd numbers in array");
				for(int i=1;i<arr.length;i++) {
					if(arr[i]%2!=0) {
						System.out.println(+arr[i]);
					}
				}
	}

}
