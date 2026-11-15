import java.util.Scanner;

public class ContainsAny3 
{
    public static boolean validation(int value) 
    {
        
        if (value % 5 == 0 || value % 2 != 0) 
            {
                return true;
            }   return false;
        
    }
    
    
    public static void main (String[]args) 
    {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Introduce a sequence of positive numbers. To exit, introduce a negative number: ");
        int value = keyboard.nextInt();
        boolean oddorfive = false;
        
        while (value >= 0)
        {
            if (validation(value)) 
                {
                    oddorfive = true;
                }
            System.out.print("Introduce the next value: ");
            value = keyboard.nextInt();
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