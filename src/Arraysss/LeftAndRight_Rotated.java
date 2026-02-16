package Arraysss;

import java.util.Arrays;
import java.util.Scanner;

public class LeftAndRight_Rotated
{



    // Reverse Function
    public static void Q11(int arr[], int i, int j) {

        while (i < j) {

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
    }


    // Left and Right Rotation Function
    public static void leftAndRight() {

        Scanner sc = new Scanner(System.in);

        // Size Input
        System.out.print("Enter the Size of Array: ");
        int size = sc.nextInt();

        int array[] = new int[size];

        // Array Input
        for (int k = 0; k < size; k++) {

            System.out.print("Enter value at index " + k + ": ");
            array[k] = sc.nextInt();
        }

        System.out.println("Input Array: " + Arrays.toString(array));


        // Rotation Input
        System.out.print("Enter Rotation Count: ");
        int rotatedBy = sc.nextInt();

        // Handle Large Rotation
        rotatedBy = rotatedBy % size;


        // Position Input with Validation
        char position;

        while (true) {

            System.out.print("Enter Rotation Direction (L or R): ");
            position = sc.next().charAt(0);

            position = Character.toUpperCase(position);

            if (position == 'L' || position == 'R') {
                break;
            }
            else {
                System.out.println("❌ Invalid Input! Please enter only L or R.");
            }
        }


        // Right Rotation
        if (position == 'R') {

            Q11(array, 0, size - rotatedBy - 1);
            Q11(array, size - rotatedBy, size - 1);
            Q11(array, 0, size - 1);

        }

        // Left Rotation
        else if (position == 'L') {

            Q11(array, rotatedBy, size - 1);
            Q11(array, 0, rotatedBy - 1);
            Q11(array, 0, size - 1);
        }


        // Final Output
        System.out.println("Rotated Array: " + Arrays.toString(array));

    }





    public static void main(String[] args)
    {

        leftAndRight();
    }
}
