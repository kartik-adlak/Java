package loops;

import java.util.Scanner;

public class Break_Switch_Statement
{

    public static void Que1()
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        switch(n){
            case 1:{
                System.out.println("Monday");
            }
            break;
            case 2:{
                System.out.println("Tuesday");
            }
            break;
            case 3:{
                System.out.println("Wednesday");
            }
            break;
            case 4:{
                System.out.println("Thursday");
            }
            break;
            case 5:{
                System.out.println("Friday");
            }
            break;
            case 6:{
                System.out.println("Saturday");
            }
            break;
            case 7:{
                System.out.println("Sunday");
            }
            break;

            default:{
                System.out.println("Invalid input");
            }
        }
    }
    public static void main(String[] args)
    {
        int number = 65;
        String category ;

        switch (number / 10)
        {
            case 0:
                category = "0-9";
                break;
            case 1:
                category = "10-19";
                break;
            case 2:
                category = "20-29";
                break;
            case 3:
                category = "30-39";
                break;
            case 4:
                category = "40-49";
                break;
            case 5:
                category = "50-59";
                break;
            default:
                category = "60 or above";
                break;
        }

        System.out.println("The number " + number + " falls into the category: " + category);
    }
}


