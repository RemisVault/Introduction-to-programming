import java.util.Scanner;

public class Sequence2Elements 
{
    
    public static void main(String[]args)
    {
        Scanner keyboard = new Scanner(System.in);

        int number1;
        int number2;
        int i = 0;
        boolean ascending = true;

        System.out.println("The sequence must have at least two numbers");
        System.out.println("To end the sequence, type 0");
        System.out.print("Introduce the first number of the sequence: ");
        
        number1 = keyboard.nextInt();
        if (number1 != 0) 
            {
                i++;
            }

        while (true) 
            {
                System.out.print("Introduce thhe next value: ");
                number2 = keyboard.nextInt();
                if (number2 == 0) 
                    {
                        if (i < 2) 
                            {
                                System.out.println("You need to introduce at least two values");
                                continue;
                            } else 
                                {
                                    break;
                                }
                    }
                if (number1 >= number2) 
                    {
                        ascending = false;
                    }
                number1 = number2;
                i++;
            }
        
        if (ascending == true) 
            {
                System.out.print("The sequence is in ascending order");
            } else 
                {
                    System.out.print("The sequence is NOT in ascending order");
                }

        keyboard.close();
    }

}
