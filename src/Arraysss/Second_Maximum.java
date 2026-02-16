package Arraysss;

public class Second_Maximum
{
    public static void main(String[] args)
    {
        int [] arr = {12,34,55,7,98,89,13};

        int max = Integer.MIN_VALUE;
        int secMax = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] > max)
            {
                max = arr[i];
            }
        }

        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] >secMax && arr[i] != max)
            {
                secMax = arr[i];
            }
        }
        System.out.println(max);
        System.out.println(secMax);

    }
}
