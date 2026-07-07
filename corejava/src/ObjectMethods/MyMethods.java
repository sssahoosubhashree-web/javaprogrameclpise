package ObjectMethods;
class Student{
	String name;
	int age;
	//alt+s
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + "]";
	}
		
}

public class MyMethods {
	public static void main(String[] args) {
	Student s=new Student();
		//String  s= new String("Rooman");
		s.name="subha";
		s.age=22;
		System.out.println(s.toString());
	}

}
