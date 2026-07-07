package Encapsulation;

class Printer {

    public void print1(int a) {
        System.out.println("Inside print1 int");
    }

    public void print2(double a) {
        System.out.println("Inside print2 double");
    }

    public void print3(String a) {
        System.out.println("Inside print3 String");
    }

    public void print4(float a, int b) {
        System.out.println("Inside print4 int & float");
    }

	/*
	 * public void print5(float a, int b) {
	 * System.out.println("Inside print5 String & double"); }
	 */
    public void print6(int a, float b, String c) {
        System.out.println("Inside print6 int, float, String");
    }

    public void print7(String a, float b, int c) {
        System.out.println("Inside print7 String, float, int");
    }
}

public class Methodoverloading {

    public static void main(String[] args) {

        Printer p1 = new Printer();

        p1.print1(100);
        p1.print1(100);
        //p1.print(100,200);
//        p1.print1(10);
//        p1.print1(10.5);
//        p1.print1("Hello");
//        p1.print("java",5.5);
//        p1.print1(10,3.2f,"Hi");
//        p1.print1("code",2.5f,7);
    }
}