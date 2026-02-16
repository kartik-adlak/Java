package Arraysss;

import java.util.Scanner;

public class PrintPositive
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your array Size : ");
        int n = sc.nextInt();
        int [] arr = new int[n];

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++)
        {
            System.out.print("Enter your " + i + " Element : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Your Positive Elements Are ----> ");
        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i]>0)
                System.out.print(arr[i] + " ");
        }
    }
}
