package FinalKeyword;
class MyFinal{
//final class MyFinal - it cannot be extened/inherited

	 public void nonFinal() {
		 System.out.println("inside nonfinal method");
	 }
	 public final void m1() {
		 System.out.println("m1() is a final method canot be overidden");
	 }
		/*
		 * abstract-compulsory overide public abstract final void m2(); final-cannot be
		 * overidden
		 */
	 }
 
	 class Mychild extends MyFinal{
		 @Override
		 public void nonFinal()
		 {
			 System.out.println("overriding nonfinal in child class");
		 }
//	 final method can not be overidden
//	 @overideFinal
//	 public void m1() {
//	 }
	 }
 

public class MyExecution {
   public static void main(String[] args) {
	Mychild c=new Mychild();
	c.nonFinal();
	c.m1();
//	    double A=100.01;
//	   System.out.println(A);
//	   A=100.09;
//	   System.out.println(A);
//	   System.out.println(Math.PI);
}

}
