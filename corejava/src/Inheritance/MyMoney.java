package Inheritance;
class Bank {

    Bank() {
        System.out.println("Bank Constructor Called");
        System.out.println("Rate of Interest: 6.5%");
    }
    public static void withdraw() {
    	System.out.println("bank allows to withdraw");
    }
}


class SBI extends Bank {
	 
	
    SBI() {
        super();   
        System.out.println("SBI Constructor Called");
        System.out.println("Rate of Interest: 8.5%");
        
    }
}


public class MyMoney {

    public static void main(String[] args) {

       SBI obj = new SBI(); 
        SBI.withdraw();

    }
}
