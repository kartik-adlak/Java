package Arraysss;

import java.util.Arrays;

public class New
{
    public static void Q11(int arr[], int i, int j)
    {
        while(i<j)
        {
            int temp = 0;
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
        int [] arr = {1,2,3,4,5};
        Q11(arr, 0,3);
        Q11(arr, 4,4);
        Q11(arr, 0,4);

    }
}
