package MyExceptions;
import java.util.Scanner;
class underAgeException extends Exception{
	
		public underAgeException(String msg) {
		super(msg);
		}
	}
class MyLicense{
	public void applyLicense() throws underAgeException {
		 Scanner scan=new Scanner(System.in);
		 System.out.println("enter ur age");
		 int age=scan.nextInt();
		 if(age<18) {
			throw new underAgeException("you are not eligible as you are below 18");
	}
		 else {
		 System.out.println("you are eligible for lincense.kindly,collect it after 20 days");
}
}
}
public class MyCustomExp {

	public static void main(String[] args) {
		MyLicense m1= new MyLicense();
		
		try {
			m1.applyLicense();
		} catch (underAgeException e) {
			// TODO Auto-generated catch block
			 System.out.println(e.getMessage());
		}
}
}
