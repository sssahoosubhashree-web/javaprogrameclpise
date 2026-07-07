package MyExceptions;
import java.util.Scanner;

public class MyExp1 {
	public static void main(String[] args) {
		System.out.println("connection established");
		Scanner scan=new Scanner (System.in);
		try {
			System.out.println("Enter ur age");
			int age = scan.nextInt();
			System.out.println("Age entered is "+age );

			
		}
		catch(Exception e) {
			System.out.println("age cannot be string.kindly,provide integer");
		}
	   System.out.println("connection terminated gracefully");
	}

}
