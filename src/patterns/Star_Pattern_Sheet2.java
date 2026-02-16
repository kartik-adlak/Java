package patterns;

public class Star_Pattern_Sheet2
{

    public static void q11()
    {
        System.out.println("Question no -> 11");

        // Upper Part
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor-(r+1) ; c++)
            {
                System.out.print("  ");
            }
            for (int c = 0; c < r+1 ; c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Lower Part
        nor = 4;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c <= r; c++)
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





    public static void Q11()
    {
        System.out.println("Question no = 11");
        // Upper Part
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
            System.out.println();
            r++;
        }

        // Lower Part
        nor = 4;
        r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<=r)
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






    public static void q12()
    {
        System.out.println("Question no -> 12");
        // Upper Part
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < r+1; c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Lower part
        nor = 4;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c <= nor-(r+1); c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }




    public static void Q12()
    {
        System.out.println("Question no = 12");
        // Upper part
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

        // Lower Part
        nor = 4;
        r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<= nor-(r+1))
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;
        }
    }






    public static void q13()
    {
        System.out.println("Question no -> 13");
        // Upper part
        int  nor = 5;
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

        // Lower Part

        for (int r = 1; r < nor; r++)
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




    public static void Q13()
    {
        System.out.println("Question no = 13");
        // Upper part
        int  nor = 5;
        int r = 0;
        while ( r < nor)
        {
            int c = 0;
            while ( c < r)
            {
                System.out.print("  ");
                c++;
            }
             c = 0;
            while ( c <= nor-(r+1))
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;
        }

        // Lower Part

         r = 1;
        while ( r < nor)
        {
            int c = 0;
            while ( c < nor-(r+1))
            {
                System.out.print("  ");
                c++;
            }
             c = 0;
            while ( c <= r)
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;

        }

    }







    public static void q14()
    {
        System.out.println("Question no -> 14");
        //Upper Part
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c <= nor-(r+1); c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Lower part

        for (int r = 1; r < nor; r++)
        {
            for (int c = 0; c < r+1; c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }



    public static void Q14()
    {
        System.out.println("Question no -> 14");
        int nor = 5;
        int r = 0;
        // Upper Part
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

        r = 1;
        while (r<nor)
        {
            int c = 0;
            while (c<(r+1))
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;
        }
    }




    public static void q15()
    {
        System.out.println("Question no -> 15");
        int nor = 5;
        // Upper Part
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
            for (int c = 0; c <= nor-(r+1); c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Lower Part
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
            for (int c = 0; c <= r; c++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }





    public static void Q15()
    {
        System.out.println("Question no = 15");
        int nor = 5;
        int r = 0;
        // Upper Part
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
            while (c<=nor-(r+1))
            {
                System.out.print("* ");
                c++;
            }
            System.out.println();
            r++;
        }

        // Lower Part
        r = 0;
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
            while (c<r+1)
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
//        q11();
        System.out.println();
        Q11();
        System.out.println();
//        q12();
        System.out.println();
        Q12();
        System.out.println();
//        q13();
        System.out.println();
        Q13();
        System.out.println();
//        q14();
        System.out.println();
        Q14();
        System.out.println();
//        q15();
        System.out.println();
        Q15();

    }
}
