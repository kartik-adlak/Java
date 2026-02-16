package Arraysss_PracticeSheet2;

import java.util.Arrays;

public class Main
{
    /*
    Que 1. Write a program to swap two elements of an
           array at given indices i and j.
     */
    public static void Q1(int [] arr, int i , int j)
    {
        int temp;
        temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        System.out.println(Arrays.toString(arr));

    }



    /*
    Que 2. Write a Java program to reverse an array
           using the swapping technique.
     */
    public static void Q2(int [] arr, int i , int j)
    {
        while (i<j)
        {
            int temp;
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
        System.out.println(Arrays.toString(arr));
    }


    /*
    Que 3. Write a Java program to swap the portion of
           the array after the given index k. The portion of the
           array starting from index k+1 to the end should be
           reversed.
     */
    public static void Q3(int [] arr , int k)
    {
        int i = k+1;
        int j = arr.length-1;

        while (i<j)
        {
            int temp;
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
        System.out.println(Arrays.toString(arr));
    }


    public static void main(String[] args)
    {
//        int [] arr = {1,2,3,4,5};
//        Q1(arr,1 ,3);
//        Q2(arr,0,4);

        int [] arr = {1,2,3,8,7,5,4};
        int k = 2;
        Q3(arr,k);

    }
}
