package Array;
import java.util.Scanner; 
public class ThreeDArray {


   public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int[][][] a = new int[2][3][4];

        for (int b = 0; b < 2; b++) {
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 4; c++) {
                    System.out.print("Enter element at [" + b + "][" + r + "][" + c + "]: ");
                    a[b][r][c] = scan.nextInt();   
                }
            }
        }

        for (int b = 0; b < 2; b++) {
            System.out.println("Block " + b + ":");
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 4; c++) {
                    System.out.print(a[b][r][c] + " ");  
                }
                System.out.println();   
            }
            System.out.println();
        }

        scan.close();
    }
}