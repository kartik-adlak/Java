package Arraysss;

import java.util.Scanner;

public class Even_Array_Q13
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        //Size input
        System.out.print("Enter size of array : ");
        int n = sc.nextInt();
        int [] arr = new int[n];

        // Element input
        for (int i = 0; i < n; i++)
        {
            System.out.print("Enter Array " + i + " element :"  );
            arr[i] = sc.nextInt();
        }

        // count even numbers
        int count = 0;
        for (int i = 0; i < n; i++)
        {
            if (arr[i] % 2 == 0)
            {
                count++;
            }
        }

        // create new even number
        int [] evenArr = new int[count];

        // store even numbers

        int j = 0;

        for(int i = 0; i < n; i++)
        {
            if(arr[i] % 2 == 0)
            {
                evenArr[j] = arr[i];
                j++;
            }
        }

        // Step 6: Print even array
        System.out.println("Even Array:");

        for(int i = 0; i < evenArr.length; i++)
        {
            System.out.print(evenArr[i] + " ");
        }

    }

}
