package Array;
import java.util.Scanner;

public class jagged5 {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int[][][] a=new int[2][][];
		a[0]=new int[3][4];
		a[1]=new int[4][3];
		for(int r=0;r<a.length;r++) {
			for(int c=0;c<a[r].length;c++) {
				for(int k=0;k<a[c].length;k++)
				{
					System.out.println("enter data of building a["+ r +"]["+c +"]");
					a[r][c] [k]  =scan.nextInt();
				}
			}

		}
	}
}
		
		
	


