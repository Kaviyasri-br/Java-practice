package javacourse;

public class stringeg {
	int rollno;
	String name;
	static String college="manakulam";
	stringeg(String n,int r){
	name=n;
	rollno=r;
}
static void change() {
	college="MVIT";
}
void display()
{
	System.out.println(name+" "+rollno+" "+college);
	}
public static void main(String[] args) {
stringeg.change();
stringeg ob=new stringeg("Nandhini",98);
stringeg ob1=new stringeg("Hema",78);
ob.display();
ob1.display();
}
}