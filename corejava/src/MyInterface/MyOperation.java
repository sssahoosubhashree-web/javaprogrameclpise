package MyInterface;
import java.util.Scanner;
interface Calculator{
	Scanner Sc= new Scanner (System.in);

	public abstract void add();
	public abstract void sub();
}
class Calci implements Calculator{
	

	public void add() {
		int a,b;
		System.out.println("enter a");
		a=Sc.nextInt();
		System.out.println("enter b");
		b=Sc.nextInt();
		System.out.println("a+b ="+(a+b));
	}
	public void sub() {
		int a,b;
		System.out.println("enter a");
		a=Sc.nextInt();
		System.out.println("enter b");
		b=Sc.nextInt();
		System.out.println("a-b ="+(a-b));
	}
}
	
class Scicalci implements Calculator{
	public void add() {
		int a,b;
		System.out.println("enter a");
		a=Sc.nextInt();
		System.out.println("enter b");
		b=Sc.nextInt();
		System.out.println("a+b ="+(a+b));
	}
	public void sub() {
		int a,b;
		System.out.println("enter a");
		a=Sc.nextInt();
		System.out.println("enter b");
		b=Sc.nextInt();
		System.out.println("a-b ="+(a-b));
	}
	
}
	
  class MathCalci implements Calculator{
	  public void add() {
			int a,b;
			System.out.println("enter a");
			a=Sc.nextInt();
			System.out.println("enter b");
			b=Sc.nextInt();
			System.out.println("a+b ="+(a+b));
		}
		public void sub() {
			int a,b;
			System.out.println("enter a");
			a=Sc.nextInt();
			System.out.println("enter b");
			b=Sc.nextInt();
			System.out.println("a-b ="+(a-b));
		}

	  
	
	}
	

public class MyOperation {
	public static void main(String[] args) {
		
	
	Calci c1=new Calci();
	Scicalci c2=new Scicalci();
	MathCalci c3=new MathCalci();
	
	c1.add();
	c1.sub();
	System.out.println();
	c2.add();
	c2.sub();
	System.out.println();
	c3.add();
	c3.sub();
	

	}
}
