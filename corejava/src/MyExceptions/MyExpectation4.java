package MyExceptions;
import java.util.Scanner;
public class MyExpectation4 {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("connection established");
		try {
		System.out.println("Enter the size of an array:");
		int n =scan.nextInt();
		int[] arr=new int[n];
		System.out.println("length of an array"+arr.length);
		}catch(Exception e) {
			System.out.println("please provide non negative integer");
		}
		System.out.println("connection terminated ");
		
	}

}
