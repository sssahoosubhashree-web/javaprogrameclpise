package Inheritance;


class Bank1 {

    public void openAccount() {
        System.out.println("Bank allows account opening");
    }

    public void deposit() {
        System.out.println("Bank allows deposit");
    }

    public void withdraw() {
        System.out.println("Bank allows withdrawal");
    }

    public void roi() {
        System.out.println("Bank interest rate is 6%");
    }
}

class SBI1 extends Bank1 {

    @Override
    public void roi() {
        System.out.println("SBI interest rate is 8%");
    }

    @Override
    public void withdraw() {
        System.out.println("SBI allows withdrawal with minimum balance rule");
    }
}

class HDFC1 extends Bank1 {

    @Override
    public void roi() {
        System.out.println("HDFC interest rate is 7.5%");
    }
}

class ICICI extends Bank1 {

    @Override
    public void roi() {
        System.out.println("ICICI interest rate is 7%");
    }
}

public class MyMoney1 {

    public static void main(String[] args) {

        Bank1 b;

        b = new SBI1();
        b.openAccount();
        b.deposit();
        b.withdraw();
        b.roi();

        System.out.println();

        b = new HDFC1();
        b.openAccount();
        b.deposit();
        b.withdraw();
        b.roi();
        System.out.println();
        
        b = new ICICI();
        b.openAccount();
        b.deposit();
        b.withdraw();
        b.roi();
        System.out.println();
    }
}

