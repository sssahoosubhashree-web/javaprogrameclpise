package Array;

import java.util.Scanner;

public class Myarray1 {
public static void main(String[] args) {		
	Scanner scan = new Scanner(System.in);
		int[] a =new int[5];
//		storing data
		for(int i=0;i<=4;i++)
		{
			System.out.println("Enter data for a["+i+"]");
			a[i]= scan.nextInt();
		}
//		accessing data
			for(int i=0;i<=4;i++)
			{
				System.out.println(a[i]);
			}
		}

}
