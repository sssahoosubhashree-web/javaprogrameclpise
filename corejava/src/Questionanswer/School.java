package Questionanswer;

import java.util.Scanner;

class School
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int[][] marks = new int[2][4];   // 2 classrooms, 4 students each

        // Taking input
        for(int i = 0; i < 2; i++)
        {
            System.out.println("Enter marks for Classroom " + (i+1) + ":");
            for(int j = 0; j < 4; j++)
            {
                System.out.print("Student " + (j+1) + ": ");
                marks[i][j] = sc.nextInt();
            }
        }

        // Displaying marks
        System.out.println("\nStudent Marks:");
        for(int i = 0; i < 2; i++)
        {
            System.out.println("Classroom " + (i+1) + ":");
            for(int j = 0; j < 4; j++)
            {
                System.out.println("Student " + (j+1) + " Marks: " + marks[i][j]);
            }
        }
    }
}
