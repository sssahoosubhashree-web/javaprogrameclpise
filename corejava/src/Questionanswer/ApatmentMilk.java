package Questionanswer;

import java.util.Scanner;

class ApartmentMilk
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int[][] milk = new int[3][4];

        // storing data
        for(int i = 0; i < 3; i++)
        {
            for(int j = 0; j < 4; j++)
            {
                System.out.println("Enter milk packets for Floor " + (i+1) + 
                                   " House " + (j+1) + ":");
                milk[i][j] = sc.nextInt();
            }
        }

        // accessing data
        for(int i = 0; i < 3; i++)
        {
            System.out.println("Floor " + (i+1));
            for(int j = 0; j < 4; j++)
            {
                System.out.println("House " + (j+1) + 
                                   " Milk Packets: " + milk[i][j]);
            }
        }
    }
}
