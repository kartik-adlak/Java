package Arraysss;

import java.util.*;

public class Main {

    // kth element
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter elements:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        Arrays.sort(arr);

        System.out.println("Kth Smallest = " + arr[k-1]);
        System.out.println("Kth Largest = " + arr[n-k]);
    }
}

