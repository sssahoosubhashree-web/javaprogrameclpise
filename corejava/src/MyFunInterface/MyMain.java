package MyFunInterface;
interface Opns{
	void add(int a,int b);
}

/*
 * class Calc implements Opns{
 *  public void add(int a,int b) { 
 *   int c=a+b;
 * System.out.println("sum is " +c); } }
 */
public class MyMain {
	public static void main(String[] args) {
//		Calc c=new Calc();
//		c.add(100 ,200);
		Opns m=(int a,int b)->{
				int c=a+b;
		System.out.println("sum is "+c);
	};
	m.add(100, 200);

}
}
