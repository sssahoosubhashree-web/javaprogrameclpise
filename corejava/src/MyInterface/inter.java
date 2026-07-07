package MyInterface;
interface A{
	public abstract void m1();
}
interface B{
	public abstract void m2();
}
interface  C extends A,B{
	
}
class MyBeta implements C {
	
}
class MyAlpha implements A,B{
	
	@Override
	public void m1() {
		System.out.println("inside m1()");
	}
	
}

public class inter {
	public static void main(String[] args) {
		MyAlpha m=new MyAlpha();
		m.m1();
		
	}
	

}
