package Arraysss;

public class Linear_Search
{
    public static void main(String[] args)
    {
        int [] arr = {12,34,65,87,-2,-84,7,-22,54};
        int target = 87;

        boolean flag = false; // false means target array me nahi hai
        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] == target)
            {
                flag = true; // true means target array me hai
                break;
            }
        }
        if (flag == true)
        {
            System.out.println("Target Exists in Array ");
        }
        else
        {
            System.out.println("Target missing in Array ");
        }
    }
}
