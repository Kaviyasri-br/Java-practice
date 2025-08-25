package javacourse;

public class linearrecursion {
	static void linear_recursion(int n) {
		if(n==0) {
			return;
		}System.out.print(n+",");
		linear_recursion(n-1);
		System.out.print(n+",");
	}

	public static void main(String[] args) {
		linear_recursion(5);
	}

}
