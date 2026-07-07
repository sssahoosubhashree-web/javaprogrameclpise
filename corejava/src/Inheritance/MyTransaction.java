package Inheritance;

class CreditCard{
	public void CreditLimit() {
		System.out.println("Credit limit upto 50000");
	}
}
class Axiscard extends CreditCard{
	@Override
	public void CreditLimit() {
		System.out.println("inside Axis card Credit limit()");
//		super.CreditLimit();
	}
}
public class MyTransaction {
	public static void main(String[] args) {
		Axiscard a=new Axiscard();
		a.CreditLimit();
	}

}
