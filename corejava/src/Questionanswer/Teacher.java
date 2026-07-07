package Questionanswer;

import java.util.Scanner;

class Teacher
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        String[] students = new String[5];   // array to store 5 student names

        // Taking input
        for(int i = 0; i < 5; i++)
        {
            System.out.println("Enter name of student " + (i+1) + ":");
            students[i] = sc.nextLine();
        }

        // Displaying names
        System.out.println("\nList of Students:");
        for(int i = 0; i < 5; i++)
        {
            System.out.println("Student " + (i+1) + ": " + students[i]);
        }

    }
}
