package Array;
import java.util.Scanner;
public class Array6 {
	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);

	int[][]ar=new int[2][4];

	 for(int r=0;r<2;r++) {
		 for(int c=0;c<4;c++)
		 {
	System.out.println("Enter data for a["+ r +"][" + c +"]");
	ar[r][c] = scan.nextInt();
	
		 
	}

}
	 for(int r=0;r<2;r++) {
		 for(int c=0;c<4;c++) {
			 System.out.print(ar[r][c] +" ");
		 }
		 System.out.println();
	 }
	}
}
