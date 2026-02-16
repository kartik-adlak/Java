package switch_Statement;

public class Main
{

/*1. Write a program that assigns a number represenng a weekday (1-7) to a
     variable and prints the corresponding day of the week.
*/

    public static void printDay(int n) { // static method
        switch (n) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;


            default:
                System.out.println("Invalid day! Please enter number between 1-7.");
        }
    }



/* 2. Write a program that assigns a character represenng gender ('M' for
      Male, 'F' for Female) to a variable and prints the corresponding gender.
*/
    public static void printGender(char g)
    {
        g = Character.toUpperCase(g);
        switch (g)
        {
            case 'M':
                System.out.println("Gender: Male");
                break;


            case 'F':
                System.out.println("Gender: Female");
                break;

            case 'O':
                System.out.println("Gender: Other");
                break;

            default:
                System.out.println("Invalid gender! Use M, F or O.");
        }
    }





/* 3. Write a program that assigns the month number (1-12) to a variable and
      prints the month name.
 */
    public static void printMonth(int n)
    {
        switch (n)
        {
            case 1:
                System.out.println("January");
                break;

            case 2:
                System.out.println("February");
                break;

            case 3:
                System.out.println("March");
                break;

            case 4:
                System.out.println("May");
                break;

            case 5:
                System.out.println("June");
                break;

            case 6:
                System.out.println("July");
                break;

            case 7:
                System.out.println("August");
                break;

            case 8:
                System.out.println("September");
                break;

            case 9:
                System.out.println("September");
                break;

            case 10:
                System.out.println("October");
                break;

            case 11:
                System.out.println("November");
                break;

            case 12:
                System.out.println("December");
                break;

            default:
                System.out.println("Invalid month! Enter 1-12.");
        }
    }



    /* 4. Write a program that assigns a character ('N', 'S', 'E', 'W') to a variable
         and prints the corresponding direcon (North, South, East, West).
     */

    public static void printDirection(char d)
    {
        d = Character.toUpperCase(d);
        switch (d)
        {
            case 'N':
                System.out.println("North");
                break;

            case 'S':
                System.out.println("South");
                break;

            case 'E':
                System.out.println("East");
                break;

            case 'W':
                System.out.println("West");
                break;

            default:
                System.out.println("Wrong Input");

        }
    }

    public static void main(String[] args)
    {
        printDay(1);
        System.out.println();

        printMonth(3);
        System.out.println();

        printGender('M');
        System.out.println();

        printDirection('N');

    }
}
