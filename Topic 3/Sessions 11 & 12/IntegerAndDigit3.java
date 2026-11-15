import java.util.Scanner;

public class IntegerAndDigit3
{

    public static void main(String[]args) 
    {

        int number, digit, keepnumber;
        boolean contains = false;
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
        keepnumber = number;

        if (number == 0) 
            {

                if (digit == 0) 
                    {
                        contains = true;
                    }

            }
        else 
        {
            while (number != 0 && contains == false)  
            {
                int validation = number % 10;
                if (validation == digit) 
                {
                    contains = true;
                }   
                number = number / 10;
            }
        }
        if (contains == true) 
            {

                System.out.printf("The digit %d is contained in the number %d", digit, keepnumber);

            } else 
                {
                    System.out.printf("The digit %d is NOT contained in the number %d", digit, keepnumber);
                }
        keyboard.close();
    }

}