package MyExceptions;

import java.util.Scanner;

class ATM{
	public void m1()throws Exception {
		

Scanner sc=new Scanner(System.in);
System.out.println("Connection established");
try {
System.out.println("Enter a:");
int a=sc.nextInt();
System.out.println("Enter b:");
int b=sc.nextInt();
int c=a/b;
System.out.println("result of a/b is "+c);
} 
catch(Exception e) {
	System.out.println("sorry for inconvenience.we will get back soon");
	throw e;
}
finally {
System.out.println("connection terminated");
sc.close();
	}	
}
}
public class MyRethrow {

	public static void main(String[] args) {
		 ATM m = new ATM();
		 try {
			 m.m1();
		 }catch(Exception e) {
			 System.out.println("Exception caught in main");
			 //e.printStackTrace();
		 }
		

	}

}
