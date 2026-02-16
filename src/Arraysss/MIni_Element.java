package Arraysss;

import java.util.Scanner;

public class MIni_Element
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your Array size : ");
        int n = sc.nextInt();
        int [] arr = new int [n];

        // Input
        for (int i = 0; i < n ; i++)
        {
            System.out.print("Enter you " + i + " Element : ");
            arr[i] = sc.nextInt();

        }

        // Print Array
        System.out.print("Array Elements: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int min = arr[0];
        for (int i = 0; i < n; i++)
        {
            if (arr[i] < min)
            {
                min = arr[i];
            }
        }
        // Output
        System.out.println("Minimum Element = " + min);
    }
}
