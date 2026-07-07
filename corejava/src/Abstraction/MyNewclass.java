package Abstraction;
abstract class MyAbstract{
	 static int a=10;
	 
	 static {
		 System.out.println("inside static block");
	 }
	 public static void m1() {
		 System.out.println("inside static method");
	 }
	 int x=100;
	 {
		 System.out.println("inside instance block");
	 }
	 public MyAbstract() {
		 System.out.println("inside constructor");
	 }
	 public void m2() {
		 System.out.println("inside instance method");
	 }
	 public abstract void m3();
	 
	 
	 
}


public class MyNewclass {
	public static void main(String[] args) {
		
	}

}
