import java.util.Scanner;

class Handling
{
    public static void tiMethod(int n)
    {
        try
        {
            System.out.println("10000");
            tilMethod(n);
            System.out.println("Coders");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void tilMethod(int n) throws Exception
    {
        try
        {
            int x = 100 / n;

            if(n == 10)
            {
                throw new Exception("Input is 10");
            }

            if(n == 15)
            {
                throw new Exception("Input is 15");
            }

            System.out.println("Completed");
        }
        catch(ArithmeticException e)
        {
            System.out.println("ArithmeticException: " + e.getMessage());
        }
        finally
        {
            System.out.println("Finally");
        }
    }
}

public class Test
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of inputs: ");
        int count = sc.nextInt();

        for(int i = 1; i <= count; i++)
        {
            System.out.print("Enter number: ");
            int n = sc.nextInt();

            Handling.tiMethod(n);
            System.out.println();
        }
    }
}