package MyExceptions;
import java.util.Scanner;
public class MyExpectation3 {
	public static void main(String[] args) {
		Scanner scan =new Scanner(System.in);
		System.out.println("connection established");
		 int[]arr = new int [3];
		 arr[0]=10;
		 arr[1]=20;
		 arr[2]=30;
		 try {
		 System.out.println("Enter the index u need to access:");
		 int index = scan.nextInt();
		 System.out.println(arr[index]);
		 }catch(Exception e) {
			 System.out.println("Enter a valid index");
		 }
		System.out.println("connection terminated");

		
	}

}
