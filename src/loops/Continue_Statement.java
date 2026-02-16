package loops;

public class Continue_Statement
{
    public static void main(String[] args)
    {
        // For loop using
//        for(int i = 0; i < 5; i++)
//        {
//            if(i==3)
//            {
//                continue;
//            }
//            System.out.println(i);
//            System.out.println("India");
//            System.out.println("Virat");
//        }


        // While loop using

        int i = 0;
        while (i<5)
        {
            if (i==3)
            {
               continue;
            }
            System.out.println(i);
            System.out.println("India");
            System.out.println("Virat");
            i++;
        }
    }
}
