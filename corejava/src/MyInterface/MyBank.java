package MyInterface;
interface ATM{
public abstract void withdraw();
public  abstract void deposit();

}
class SBI implements ATM{

	@Override
	public void withdraw() {
		// TODO Auto-generated method stub
		System.out.println("amount is withdrawed from SBI");
		
	}

	@Override
	public void deposit() {
		// TODO Auto-generated method stub
		System.out.println("amount is deposited in SBI");
		
	}
	public void specialroi() {
		System.out.println("SBI offers 8.5% ROI");
	}
	
}
class canara  implements ATM{

	@Override
	public void withdraw() {
		// TODO Auto-generated method stub
		System.out.println("amount is withdrawed from canara");
		
	}

	@Override
	public void deposit() {
		// TODO Auto-generated method stub
		System.out.println(" amount is deposited in canara");
		
	}
	
}
class axis implements ATM{

	@Override
	public void withdraw() {
		// TODO Auto-generated method stub
		System.out.println(" amount is withdrawing from axis");
		
	}

	@Override
	public void deposit() {
		// TODO Auto-generated method stub
		System.out.println("amount is deposited in axis");
		
	
	}
	
}
class  Plutonmall{
	public  static void getinstalled(ATM at) {
	at.withdraw();
	at.deposit();
}
}
public class MyBank {
	public static void main(String[] args) {
		
		SBI s=new SBI();
		canara c =new canara();
		axis a = new axis();
		Plutonmall.getinstalled(s);
		Plutonmall.getinstalled(c);
		Plutonmall.getinstalled(a);
		ATM at=new SBI();
		at.deposit();
		at.withdraw();
		((SBI)(at)).specialroi();
		
//		s.withdraw();
//		s.deposit();
//		System.out.println();
//		c.withdraw();
//		c.deposit();
//		System.out.println();
//		a.withdraw();
//		a.deposit();
		
	}

}
