package MyInterface;
interface Bird{
	 public  abstract void fly();
	 public  abstract void eat();
	 }
abstract class Eagle implements Bird{
	@Override
	public void fly() {
		System.out.println("Eagles fly in greater heights");
	}	
}
class GoldenEagle extends Eagle{

	@Override
	public void eat() {
		// TODO Auto-generated method stub
		System.out.println("goldeneagle feeds on fish");
		
	}
	
}
class SerpantEagle extends Eagle{

	@Override
	public void eat() {
		// TODO Auto-generated method stub
		System.out.println("Serpantagle feeds on snacks");
		
	}
}
	
public class MyEagleimpln {
	public static void main(String[] args) {
		Eagle ge= new GoldenEagle();
		Eagle se =new SerpantEagle();
		ge.fly();
		ge.eat();
		System.out.println();
		System.out.println();
		se.fly();
		se.eat();
	}
		
	}
