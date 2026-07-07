package MyFunInterface;
@FunctionalInterface
interface Calc{
  int mul(int a,int b);
//	int add(int m, int n);
	/*
	 * default void add() { 
	 * } static void add1() {
	 * 
	 * } private void add2() {
	 */	  
  }
public class MyMain3 {
	public static void main(String[] args) {
		/*
		 * Calc m1=(int a,int b)->a*b; 
		 * int res=m1.mul(10, 20);
		 * System.out.println("multiplication is "+res);
		 */
		Calc c=(a ,b)->a*b;//lambda
		int res=c.mul(10,20);
		System.out.println(res);
	}

}
