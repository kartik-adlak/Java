package Arraysss;

import java.util.Scanner;

public class Taking_Input
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Size : ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        //input
        for (int i = 0; i < arr.length; i++)
        {
            System.out.print("Enter " + i + " Element : ");
            arr[i] = sc.nextInt();
        }

        // output
        for (int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}
