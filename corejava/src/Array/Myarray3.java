package Array;

import java.util.Scanner;

public class Myarray3 {
public static void main(String[] args) {		
	Scanner sc = new Scanner(System.in);
		
			System.out.println("Enter number of students:");
					
	int n=sc.nextInt();
	sc.nextLine();
		
String[]names=new String[n];

			for(int i=0;i< n;i++){
				System.out.print("Enter name of student"+(i+1)+":");
				names[i]=sc.nextLine();
			}
			System.out.println("\nList of students:");
			for(int i=0;i<n;i++)
			{
		System.out.println((i+1) +"."+names[i]);
				
			}
				sc.close();
}

		}



