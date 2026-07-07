package Questionanswer;

import java.util.Scanner;

class Painter
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int[] rooms = new int[4];

        // storing data
        for(int i = 0; i < 4; i++)
        {
            System.out.println("Enter paint required for Room " + (i+1) + ":");
            rooms[i] = sc.nextInt();
        }

        // accessing data
        for(int i = 0; i < 4; i++)
        {
            System.out.println("Room " + (i+1) + 
                               " Paint Required: " + rooms[i]);
        }
    }
}
