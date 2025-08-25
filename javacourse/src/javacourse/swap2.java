package javacourse;

public class swap2 {

	public static void main(String[] args) {
		int a=5;
		int b=9;
		System.out.println("before swapping:a:"+a+ " b:"+b);
		a=a^b;
		b=a^b;
		a=a^b;
		System.out.println("after swapping:a:"+a+ " b:"+b);

	}

}
