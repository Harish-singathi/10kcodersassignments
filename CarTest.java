import java.util.Scanner;

class CarStopped extends Exception
{
    CarStopped(String msg)
    {
        super(msg);
    }
}

class CarPuncture extends Exception
{
    CarPuncture(String msg)
    {
        super(msg);
    }
}

public class CarTest
{
    static void stop() throws CarStopped
    {
        throw new CarStopped("Car is stopped");
    }

    static void puncture() throws CarPuncture
    {
        throw new CarPuncture("Car is Punctured");
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        try
        {
            switch(s)
            {
                case "stop":
                    stop();
                    break;

                case "puncture":
                    puncture();
                    break;
            }
        }
        catch(CarStopped e)
        {
            System.out.println("CarStopped: " + e.getMessage());
        }
        catch(CarPuncture e)
        {
            System.out.println("CarPuncture: " + e.getMessage());
        }
    }
}