package MyExceptions;

import java.util.Scanner;

class Insufficient1 extends Exception{

public  Insufficient1 (String msg) {
	super(msg);
}
			
	}
class Myaccount{
	public void withdraw() throws Insufficient1 {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the withdrawal amount:");
		int x=scan.nextInt();
		if(x>30000) {
			 throw new Insufficient1("the amount you entered is more than your saving amount:");
		}
		else {
			System.out.println("amount is successfully withdrawed");
		}
	}
}

	public class Insufficient{
		public static void main(String[] args) {
			Myaccount y=new Myaccount();
			
				try {
					y.withdraw();
				} catch (Insufficient1 e) {
					System.out.println(e.getMessage());
				}	

	}

}
