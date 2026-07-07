package MultiThreading;

class Lion{
	public void eat(){
		System.out.println("lion eats");
	}
	
}
public class Abc {
	public static void main(String[] args) {
		Lion l1=new Lion();
		Lion l2=new Lion();
		Lion l3=new Lion();
		l1.eat();
		l2.eat();
		l3.eat(); 
	}

}
