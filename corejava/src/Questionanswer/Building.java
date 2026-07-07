package Questionanswer;

import java.util.Scanner;

class Building
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int[][] building = new int[3][3];

        // storing data
        for(int i = 0; i < 3; i++)
        {
            for(int j = 0; j < 3; j++)
            {
                System.out.println("Enter value for Floor " + (i+1) + 
                                   " Room " + (j+1) + ":");
                building[i][j] = sc.nextInt();
            }
        }

        // accessing data
        for(int i = 0; i < 3; i++)
        {
            System.out.println("Floor " + (i+1));
            for(int j = 0; j < 3; j++)
            {
                System.out.println("Room " + (j+1) + 
                                   " Value: " + building[i][j]);
            }
        }
    }
}
