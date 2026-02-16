package Arraysss_PracticeSheet1;

import java.util.Arrays;
import java.util.Scanner;

public class Main
{
    /*
           Que 1. Write a program to declare, initialize, and display the
                  elements of an integer array.
     */

    public static void Q1()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Size ----> ");

        int n = sc.nextInt();
        int [] arr = new int[n];

        for (int i = 0; i < arr.length; i++)
        {
            System.out.print("Enter your " + i + " Elements ----> ");
            arr[i] = sc.nextInt();
        }

        System.out.println(Arrays.toString(arr));
    }




    public static void main(String[] args)
    {
        Q1();
    }
}
