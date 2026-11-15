import java.util.Scanner;

public class ValidIsbn2

{
    public static long CountNumbers (long number) 
    {

        int count = 0;
        while (number != 0) 
            {
                number = number / 10;
                count++;
            }
        return count;

    }

    public static boolean ValidateIsbn (long isbn)
    {
        long sum = 0;
        long valueperposition;

        for (int position = 10; position > 0; position--) 
            {

                valueperposition = isbn % 10;
                sum = sum + valueperposition * position;
                isbn = isbn / 10;

            }
        if (sum % 11 == 0) 
            {
               return true;
            } else 
                {
                    return false;
                }
    }

    public static void main(String []args)

    {
        Scanner keyboard = new Scanner(System.in);

        long isbn;

        do {
            System.out.print("Introduce a 10-digit ISBN: ");
            isbn = keyboard.nextLong();
           } while (CountNumbers(isbn) != 10);
     
        keyboard.close();
 
        if (ValidateIsbn(isbn) == true)
            {
                System.out.print("The ISBN is valid.");
            } else 
                {
                    System.out.print("The ISBN is not valid");
                }

    }
}