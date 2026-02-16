package patterns;

public class Star_Pattern_Sheet1
{

    public static void q1()
    {
        System.out.println("Question no -> 1");

        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            System.out.print("* ");
        }
    }


    public static void Q1()
    {
        System.out.println("Question no = 1");
        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            System.out.print("* ");
            r++;
        }
    }





    public static void q2()
    {
        System.out.println("Question no -> 2");

        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            System.out.println("* ");
        }
    }


    public static void Q2()
    {
        System.out.println("Question no = 2");
        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            System.out.println("* ");
            r++;
        }
    }




    public static void q3()
    {
        System.out.println("Question no -> 3");

        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }


    public static void Q3()
    {
        System.out.println("Question no = 3");
        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor+1)
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;
        }
    }



    public static void q4()
    {
        System.out.println("Question no -> 4");

        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor; c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }




    public static void Q4()
    {
        System.out.println("Question no = 4");
        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor)
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;
        }
    }




    public static void q5()
    {
        System.out.println("Question no -> 5");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < r+1; c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }




    public static void Q5()
    {
        System.out.println("Question no = 5");

        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<r+1)
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;
        }
    }





    public static void q6()
    {
        System.out.println("Question no -> 6");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c <= nor-(r+1); c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }



    public static void Q6()
    {
        System.out.println("Question no = 6");
        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<=nor-(r+1))
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;
        }
    }






    public static void q7()
    {
        System.out.println("Question no -> 7");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < r; c++)
            {
                System.out.print("  ");
            }
            for (int c = 0; c <= nor-(r+1); c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }


    public static void Q7()
    {
        System.out.println("Question no = 7");
        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<r)
            {
                System.out.print("  ");
                c++;
            }

            c = 0;
            while (c<=nor-(r+1))
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;
        }
    }




    public static void q8()
    {
        System.out.println("Question no -> 8");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor-(r+1); c++)
            {
                System.out.print("  ");
            }
            for (int c = 0; c <= r; c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }



    public static void Q8()
    {
        System.out.println("Question no = 8");
        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor-(r+1))
            {
                System.out.print("  ");
                c++;
            }

            c = 0;
            while (c<=r)
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;
        }
    }








    public static void q9()
    {
        System.out.println("Question no -> 9");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor-(r+1); c++)
            {
                System.out.print("  ");
            }

            for (int c = 0; c < r+1; c++)
            {
                System.out.print("* ");
            }

            for (int c = 0; c < r; c++)
            {
                System.out.print("* ");
            }

            System.out.println();
        }
    }





    public static void Q9()
    {
        System.out.println("Question no = 9");
        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor-(r+1))
            {
                System.out.print("  ");
                c++;
            }

            c = 0;
            while (c<r+1)
            {
                System.out.print("* ");
                c++;
            }

            c = 0;
            while (c<r)
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;
        }
    }





    public static void q10()
    {
        System.out.println("Question no -> 10");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < r; c++)
            {
                System.out.print("  ");
            }
            for (int c = 0; c <= nor-(r+1); c++)
            {
                System.out.print("* ");
            }
            for (int c = 0; c < nor-(r+1); c++)
            {
                System.out.print("* ");
            }

            System.out.println();
        }
    }




    public static void Q10()
    {
        System.out.println("Question no = 10");
        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<r)
            {
                System.out.print("  ");
                c++;
            }

            c = 0;
            while (c<=nor-(r+1))
            {
                System.out.print("* ");
                c++;
            }

            c = 0;
            while (c<nor-(r+1))
            {
                System.out.print("* ");
                c++;
            }

            System.out.println();
            r++;
        }
    }


    public static void main(String[] args)
    {
        q1();
        System.out.println();
        Q1();
        System.out.println();


        q2();
        System.out.println();
        Q2();
        System.out.println();


        q3();
        System.out.println();
        Q3();
        System.out.println();


        q4();
        System.out.println();
        Q4();
        System.out.println();


        q5();
        System.out.println();
        Q5();
        System.out.println();


        q6();
        System.out.println();
        Q6();
        System.out.println();


        q7();
        System.out.println();
        Q7();
        System.out.println();


        q8();
        System.out.println();
        Q8();
        System.out.println();


        q9();
        System.out.println();
        Q9();
        System.out.println();

        q10();
        System.out.println();
        Q10();


    }


}
