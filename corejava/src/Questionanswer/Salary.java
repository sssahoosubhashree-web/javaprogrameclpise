package Questionanswer;
import java.util.Scanner;

class Salary
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        double[] empSalary = new double[4];   // array to store 4 employees' salaries

        // Taking input
        for(int i = 0; i < 4; i++)
        {
            System.out.println("Enter salary of employee " + (i+1) + ":");
            empSalary[i] = sc.nextDouble();
        }

        // Displaying salaries
        System.out.println("\nEmployee Salaries:");
        for(int i = 0; i < 4; i++)
        {
            System.out.println("Employee " + (i+1) + " Salary: " + empSalary[i]);
        }
    }
}

