package Constructor;
class Alpha
{
	public Alpha() {
		this();
		System.out.println("i am inside Alpha()");
	}
}

public class MyConstructor {
	public static void main(String[] args) {
		Alpha a= new Alpha();
	}
	

}
