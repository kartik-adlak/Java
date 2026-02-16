package Arraysss;

import java.util.Scanner;

public class PrintNegative
{
    public static void main(String[] args)
    {
//        int [] arr = {1,2,3,-4,-6,-9,7,12,-22,3,-4};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your array Size : ");
        int n = sc.nextInt();
        int [] arr = new int[n];

        for (int i = 0; i < arr.length; i++)
        {
            System.out.print("Enter your " + i + " Element : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Your Negative Elements Are : ----> ");
        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i]<0)
                System.out.print(arr[i] + " ");
        }




    }
}
