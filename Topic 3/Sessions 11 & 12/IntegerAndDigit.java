import java.util.Scanner;

public class IntegerAndDigit
{
    public static boolean contains(int number, int digit)
    {
        if (number == 0) 
        {
            return digit == 0;
        }
        while (number > 0) 
        {
            int validation = number % 10;
            if (validation == digit) 
            {
                return true;
            }   
        number = number / 10;
        }

        return false;

    }


    public static void main(String[]args) 
    {

        int number, digit;
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Introduce a number: ");
        number = keyboard.nextInt();

        System.out.print("Introduce a number between 0 and 9: ");
        digit = keyboard.nextInt();

        while (digit < 0 || digit > 9) 
            {
                System.out.println("The number must be between 0 and 9");
                System.out.println("Try again: ");
                digit = keyboard.nextInt();
            }
        if (contains(number, digit) == true) 
            {

                System.out.printf("The digit %d is contained in the number %d", digit, number);

            } else 
                {
                    System.out.printf("The digit %d is NOT contained in the number %d", digit, number);
                }
        keyboard.close();
    }
    
}