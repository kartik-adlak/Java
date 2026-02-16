package patterns;

public class Hollow_Pattern_Sheet1
{
    public static void q1()
    {
        System.out.println("Question no -> 1");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++)
            {
                if (r == 0 || r==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }





    public static void q2()
    {
        System.out.println("Question no -> 2");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++)
            {
                if (c==0 || c==nor)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }

            }
            System.out.println();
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
                if (r==0 || r==nor-1 || c==0 || c==nor)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }





    public static void q4()
    {
        System.out.println("Question no -> 4");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++)
            {
                if (c==0 ||  c==nor || r==nor-1 )
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }




    public static void q5()
    {
        System.out.println("Question no -> 5");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++)
            {
                if (r==0 || c==0 || c==nor)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }

            }
            System.out.println();
        }
    }




    public static void q6()
    {
        System.out.println("Question no -> 6");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++)
            {
                if (r==c)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }



    public static void q7()
    {
        System.out.println("Question no -> 7");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++)
            {
                if (r+c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }




    public static void q8()
    {
        System.out.println("Question no -> 8");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor; c++)
            {
                if (r==c ||  r+c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }





















    // Hollow Patterns Assignment Part - 1
    // While Loop Print Hollow Patterns


    public static void Q1()
    {
        System.out.println("Question no = 1");
        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor+1)
            {
                if(r==0 || r==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }

                c++;
            }
            System.out.println();
            r++;
        }
    }




    public static void Q2()
    {
        System.out.println("Question no = 2");
        int nor = 5;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor+1)
            {
                if (c==0 || c==nor)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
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
                if (r==0 || r==nor-1 || c==0 || c==nor)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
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
            while (c<nor+1)
            {
                if(c==0 || c==nor || r==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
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
            while (c<nor+1)
            {
                if (r==0 || c==0 || c==nor)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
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
            while (c<nor+1)
            {
                if (r==c)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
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
            while (c<nor+1)
            {
                if (r+c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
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
            while (c<nor+1)
            {
                if (r==c || r+c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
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
            while (c<nor)
            {
                if (r==0 || r==nor-1 || r+c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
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
            while (c<nor)
            {
                if (r==0 || r==nor-1 || r==c)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }

    }


    public static void Q11()
    {
        System.out.println("Question no = 11");
        int nor = 7;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor)
            {
                if (r==nor/2 || c==nor/2)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }

    }




    public static void Q12()
    {
        System.out.println("Question no = 12");
        int nor = 7;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor)
            {
                if (r==0 || r==nor-1 || c==0 || c==nor-1 || c==nor/2)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }



    public static void Q13()
    {
        System.out.println("Question no = 13");
        int nor = 7;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor)
            {
                if (c==0 || r==nor-1 ||r==c)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }



    public static void Q14()
    {
        System.out.println("Question no = 14");
        int nor = 7;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor)
            {
                if (r==0 || c==0 || r+c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }





    public static void Q15()
    {
        System.out.println("Qustion no = 15");
        int nor = 7;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor)
            {
                if (r+c==nor-1 || r==nor-1 || c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }










    public static void Q16()
    {
        System.out.println("Question no = 16");
        int nor = 7;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor)
            {
                if (r==0 || r==c || c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }



    public static void Q17()
    {
        System.out.println("Question no = 17");
        int nor = 7;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor)
            {
                if (r==0 || c==0 || c==nor-1 || r==nor-1 || r==nor/2 || c==nor/2)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }




    public static void Q18()
    {
        System.out.println("Question no = 18");
        int nor = 7;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor)
            {
                if (r==0 || c==0 || c==nor-1 || r==nor-1 || r==c || r+c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }













    //   Hollow patterns Assignment Part 2
    // While Loop Print Hollow Patterns
    public static void a1()
    {
        System.out.println("Question no = 1");
        int nor = 6;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<11)
            {
                if( r==nor-1 || r+c == nor-1 || c-r == nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }



    public static void a2()
    {
        System.out.println("Question no = 2");
        int nor = 6;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<11)
            {
                if (r==c  || r==0 || r+c==(nor-1)*2)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }





    public static  void a3()
    {
        System.out.println("Question no = 3");
        int nor = 11;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<6)
            {
                if( c==nor/2 || r+c == nor/2 || r-c == nor/2)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }



    public static void a4()
    {
        System.out.println("Question no = 4");
        int nor = 11;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<6)
            {
                if (c==nor/2 || r+c==nor/2 || c-r==nor/2)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }



    public static void a5()
    {
        System.out.println("Question no = 5");
        int nor = 11;
        int r = 0;
        while (r< nor)
        {
            int c = 0;
            while (c<nor)
            {
                if (r+c==nor/2 || c-r==nor/2 || r-c == nor/2 || r+c == nor+(nor/2 - 1) )
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }





    public static void a6()
    {
        System.out.println("Question no = 6");
        int nor = 11;
        int r = 0;
        while (r<nor)
        {
            int c = 0;
            while (c<nor)
            {
                if (c==0 || c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
                c++;
            }
            System.out.println();
            r++;
        }
    }







    public static void main(String[] args)
    {


        a1();
        System.out.println();
        a2();
        System.out.println();
        a3();
        System.out.println();
        a4();
        System.out.println();
        a5();












//        q1();
//        System.out.println();
//        q2();
//        System.out.println();
//        q3();
//        System.out.println();
//        q4();
//        System.out.println();
//        q5();
//        System.out.println();
//        q6();
//        System.out.println();
//        q7();
//        System.out.println();
//        q8();
















//        Q1();
//        System.out.println();
//        Q2();
//        System.out.println();
//        Q3();
//        System.out.println();
//        Q4();
//        System.out.println();
//        Q5();
//        System.out.println();
//        Q6();
//        System.out.println();
//        Q7();
//        System.out.println();
//        Q8();
//        System.out.println();
//        Q9();
//        System.out.println();
//        Q10();
//        System.out.println();
//        Q11();
//        System.out.println();
//        Q12();
//        System.out.println();
//        Q13();
//        System.out.println();
//        Q14();
//        System.out.println();
//        Q15();
//        System.out.println();
//        Q16();
//        System.out.println();
//        Q17();
//        System.out.println();
//        Q18();

    }
}










/*
   public static void q9()
        {System.out.println("q9  sheet 2");
            int nor=11;
            for(int r=0;r<nor;r++)
            {
                for(int c=0;c<nor;c++)
                {
                    if(c==0 || c==nor-1 || r+c==nor/2 || c-r==nor/2 || r-c ==nor/2 || r+c==nor-1+(nor/2 -1))
                    {
                        System.out.print("* ");
                    }

                    else {
                        System.out.print("  ");
                    }

                }
                System.out.println();
            }
        }




        public static void q8()
        {System.out.println("q8 sheet 2");

            int nor=11;
            for(int r=0;r<nor;r++)
            {
                for(int c=0;c<nor;c++)
                {
                    if(r==nor/2 || r+c==nor/2 || c-r == nor/2 || r-c == nor/2 || r+c == nor+(nor/2-1))
                    {
                        System.out.print("* ");
                    }

                    else
                    {
                        System.out.print("  ");
                    }

                }
                System.out.println();
            }
        }




        public static void q7()
        {
            System.out.println("q7 sheet 2");
            int nor=11;
            for(int r=0;r<nor;r++)
            {
                for(int c=0;c<nor;c++)
                {
                    if(c==nor/2 || r+c == nor/2 || c-r==nor/2 || r-c == nor/2 || r+c==nor+(nor/2 - 1))
                    {
                        System.out.print("* ");
                    }
                    else
                    {
                        System.out.print("  ");
                    }

                }
                System.out.println();
            }


        }

        public static void q6()
        {
            System.out.println("q6 sheet 2");
            int nor=11;
            for(int r=0;r<nor;r++)
            {
                for(int c=0;c<nor;c++)
                {
                    if(c==0 ||c==nor-1 || r==c || r+c==nor-1 )
                    {
                        System.out.print("* ");
                    }
                    else
                    {
                        System.out.print("  ");
                    }

                }
                System.out.println();
            }
        }

        public static void q5()
        {
            System.out.println("q5 sheet 2");
            int nor=11;
            for (int r=0;r<nor;r++)
            {
                for(int c=0;c<nor;c++)
                {
                    if( r+c == nor/2 || c-r == nor/2 || r-c == nor/2 || r+c == nor+(nor/2 - 1) )
                    {
                        System.out.print("* ");
                    }
                    else
                    {
                        System.out.print("  ");
                    }

                }
                System.out.println();

            }
        }

        public static void q4()
        {
            System.out.println("q4 sheet 2");
            int nor=11;
            for(int r=0;r<nor;r++)
            {
                for(int c=0;c<6;c++)
                {
                    if( c==nor/2 || r+c == nor/2 || r-c == nor/2)
                    {
                        System.out.print("* ");
                    }
                    else
                    {
                        System.out.print("  ");
                    }

                }
                System.out.println();
            }

        }

        public static void q3()
        {
            System.out.println("q3 sheet 2");
            int nor=11;
            for(int r=0;r<nor;r++)
            {
                for(int c=0;c<6;c++)
                {
                    if( c==0 || r==c || r+c==nor-1 )
                    {
                        System.out.print("* ");
                    }
                    else
                    {
                        System.out.print("  ");
                    }

                }
                System.out.println();
            }
        }

        public static void q2()
        {
            System.out.println("q2 sheet 2");
            int nor=6;
            for(int r=0;r<nor;r++)
            {
                for(int c=0;c<11;c++)
                {
                    if(r==0 || r==c || r+c == (nor-1)*2 )
                    {
                        System.out.print("* ");
                    }
                    else
                    {
                        System.out.print("  ");
                    }

                }
                System.out.println();
            }
        }

        public static void q1()
        {
            System.out.println("q1 sheet 2");
            int nor=6;
            for(int r=0;r<nor;r++)
            {
                for(int c=0;c<11;c++)
                {
                    if( r== nor-1 || r+c == nor-1 || c-r == nor-1)
                    {
                        System.out.print("* ");
                    }
                    else
                    {
                        System.out.print("  ");
                    }
                }
                System.out.println();
            }
        }


        public static void q10()
        {
            System.out.println("q10 sheet 2");
            int nor=11;
            for(int r=0;r<nor;r++)
            {

                for(int c=0;c<nor;c++)
                {

                    if(r==0 || r==nor-1 || r+c==nor/2 || r-c==nor/2 || c-r==nor/2 || r+c==nor+(nor/2 -1 )  )
                    {
                        System.out.print("* ");
                    }
                    else
                    {
                        System.out.print("  ");
                    }

                }

                System.out.println();
            }
        }

 */






























/*
package patterns;

public class Hollow_Pattern_part1
{

    public static void q1()
    {
        System.out.println("Question no -> 1 ");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++) {
                if (r==0 || r==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    public static void q2()
    {
        System.out.println("Question no -> 2 ");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++) {
                if (c==0 || c==nor)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }


    public static void q3()
    {
        System.out.println("Question no -> 3 ");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++) {
                if (r==0 || r==nor-1 || c==0 || c==nor)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }


    public static void q4()
    {
        System.out.println("Question no -> 4 ");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++) {
                if (r==nor-1 || c==0 || c==nor)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }


    public static void q5()
    {
        System.out.println("Question no -> 5 ");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++) {
                if (r==0 || c==0 || c==nor)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }


    public static void q6()
    {
        System.out.println("Question no -> 6 ");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++)
            {
                if (r==c)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }



    public static void q7()
    {
        System.out.println("Question no -> 7 ");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++)
            {
                if (r+c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }




    public static void q8()
    {
        System.out.println("Question no -> 8 ");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor+1; c++)
            {
                if (r==c || r+c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }



    public static void q9()
    {
        System.out.println("Question no -> 9 ");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor; c++)
            {
                if (r==0 || r==nor-1 || r+c==nor-1 )
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }



    public static void q10()
    {
        System.out.println("Question no -> 10 ");
        int nor = 5;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor; c++)
            {
                if (r==0 || r==nor-1 || r==c )
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }


    public static void q11()
    {
        System.out.println("Question no -> 11 ");
        int nor = 7;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor; c++)
            {
                if (r==nor/2 || c==nor/2)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }



    public static void q12()
    {
        System.out.println("Question no -> 12");
        int nor = 7;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor; c++)
            {
                if (r==0 || r==nor-1 || c==0 || c==nor-1 || c==nor/2)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }



    public static void q13()
    {
        System.out.println("Question no -> 13 ");
        int nor = 7;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor; c++)
            {
                if (c==0 || r==nor-1 || r==c)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }


    public static void q14()
    {
        System.out.println("Question no -> 14 ");
        int nor = 7;
        for (int r = 0; r < nor; r++)
        {
            for (int c = 0; c < nor; c++)
            {
                if (r==0 || c==0 || r+c==nor-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }




    public static void main(String[] args)
    {
        q1();
        System.out.println();
        q2();
        System.out.println();
        q3();
        System.out.println();
        q4();
        System.out.println();
        q5();
        System.out.println();
        q6();
        System.out.println();
        q7();
        System.out.println();
        q8();
        System.out.println();
        q9();
        System.out.println();
        q10();
        System.out.println();
        q11();
        System.out.println();
        q12();
        System.out.println();
        q13();
        System.out.println();
        q14();
    }
}

 */

















