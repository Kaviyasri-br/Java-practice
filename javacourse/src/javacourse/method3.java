package javacourse;

public class method3 {
	String hello() {
		String name="hello world";
		return name;
	}

	public static void main(String[] args) {
		//with return without argument
		method3 object=new method3();
		String a=object.hello();
		System.out.println(a);
	}

}
