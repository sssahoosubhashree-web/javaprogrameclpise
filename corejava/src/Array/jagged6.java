package Array;
import java.util.Scanner;

public class jagged6 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int[][][] a= new int[2][][];
		a[0]=new int[3][4];
		a[1]=new int[4][3];
		for (int i=0;i<a.length;i++) {
	System.out.println("enter data for block" +(i + 1));
}
		scan.close();
	}
}
