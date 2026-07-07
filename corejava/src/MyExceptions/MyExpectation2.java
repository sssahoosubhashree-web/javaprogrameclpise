package MyExceptions;
import java.util.Scanner;
public class MyExpectation2 {
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("connection established");
		System.out.println("Enter int a");
		int a=Sc.nextInt();
		try {
		System.out.println("Enter int b");
		int b=Sc.nextInt();
		
			int c=a/b;
		
		System.out.println("Result of a/b is :"+c);
		}
		catch(Exception e) {
		System.out.println("Denominator cannot be 0,should be >0");
		System.exit(0);//to not execute the finally block we use this
	}
		finally {
			System.out.println("connection terminated");
			
			
			
		}
	
		
	}

}
