package javacourse;
//head recursion
public class recurssion {
	static void head_recursion(int n) {
		if(n==0) {
			return;
		}
		head_recursion(n-1);
		System.out.println(n);
	}

	public static void main(String[] args) {
		
		head_recursion(10);
		
	}

}
