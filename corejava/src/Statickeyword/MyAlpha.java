package Statickeyword;

 class Mystatic {

		static int x;
		static int y;
		static {
			System.out.println("inside staatic block");
			x=10;
			y=20;
		}
		public static void staticMethod()
		{
			System.out.println("inside static  method");
			System.out.println("Accessing static variables");
			System.out.println(x);
			System.out.println(y);
		}
		int a;
		int b;
		{
			System.out.println("inside instance block");
			a=100;
			b=200;
		}
		public void instanceMethod1()
			
		{
			System.out.println("inside instance method");
		}
		public Mystatic()
		{
			System.out.println("inside constructor");
			System.out.println("accessing instance variable");
			System.out.println(a);
			System.out.println(b);
		}
		
}
public class  MyAlpha{
	public static void main(String[] args) {
			Mystatic.staticMethod();
			Mystatic m=new Mystatic();
			m.instanceMethod1();
	  }

	}
			
