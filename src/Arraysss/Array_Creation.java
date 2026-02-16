package Arraysss;

/*
   notes :---->
   Definition of an Array ----> Array is a list of elements of the same type placed in a
                                Contiguous memory location

                                array ek list hai of elements hai jaha pe hum same type ke elements ko
                                store karte hai.
                                or elements jo hai vo Contiguous memory location me store hote hai.


   Creating an Array :-----> dataType arrName[] = new dataType[size];

                             int marks[] = new int [50];
                             int numbers[] = {1,2,3,4};

 */


import java.util.Scanner;

public class Array_Creation
{
    public static void main(String[] args)
    {
        /*
         // Creating an Array

        int marks[] = new int [10];
        int numbers[] = {1,2,3,4,5,6};
        int  moreNumbers[] = {23,456,6,8,99,100};
        String fruit[] = {"Apple", "Banana", "Mango", "Orange"};
         */

        Scanner sc = new Scanner (System.in);
        System.out.print("Enter you Size :--->  ");
        int num = sc.nextInt();
        int marks[] = new int [num];
//        int phy;
//        phy = sc.nextInt();
        System.out.print("Enter your all Subjects  marks : --> ");
        marks[0] = sc.nextInt(); //phy
        marks[1] = sc.nextInt(); //chem
        marks[2] = sc.nextInt(); //math

        System.out.println("phy : " + marks[0]);
        System.out.println("chem : " + marks[1]);
        System.out.println("math : " + marks[2]);

        // percentage calculate
        int percentage = (marks[0] + marks[1] + marks[2]) / 3;
        System.out.println("Percentage = " + percentage  + "%");




    }
}
