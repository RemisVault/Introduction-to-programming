import java.util.Scanner;

public class ContainsAny2 
{

    public static void main (String[]args) 
    {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Introduce a sequence of positive numbers. To exit, introduce a negative number: ");
        int value;
        boolean oddorfive = false;
        while (true)
        {    
            value = keyboard.nextInt();
            if (value < 0) 
            { 
                break;
            }
            if (value >= 0) 
                {
                    System.out.print("Introduce the next value: ");
                    if (value % 5 == 0 || value % 2 != 0) 
                        {
                            oddorfive = true;
                        }
                }
        }
        keyboard.close();

        if (oddorfive == true) 
            {
                System.out.print("A value is either odd or a multiple of 5");
            } else 
                {
                    System.out.print("No value is odd nor a multiple of 5");
                }
    }

}