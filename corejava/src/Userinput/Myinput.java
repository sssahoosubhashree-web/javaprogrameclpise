package Userinput;
import java.util.Scanner;
public class Myinput {
	String name;int age;boolean status;double salary;
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Myinput i=new Myinput();
		/*
		 * System.out.println(i.name); System.out.println(i.age);
		 * System.out.println(i.status); System.out.println(i.salary); i.name="raj";
		 * i.age=23; i.status=false; i.salary=25000.00; System.out.println(i.name);
		 * System.out.println(i.age); System.out.println(i.status);
		 * System.out.println(i.salary);
		 */
		System.out.println("Enter your name");
		i.name=scan.next();
		System.out.println(i.name);
		System.out.println("Enter your age");
		i.age=scan.nextInt();
		System.out.println("Enter your status");
		i.status=scan.nextBoolean();
		System.out.println("Enter your salary");
		i.salary=scan.nextDouble();
		
				
	}

}
