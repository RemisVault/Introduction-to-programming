import java.util.Scanner;

public class SequenceEvenNumbers 
{

    public static void main(String []args)
    {

        Scanner keyboard = new Scanner(System.in);

        int i = 1;
        int nextnumber;
        int multiplication = 1;

        System.out.print("Introduce the first number of the sequence.\nTo finish the program enter 0: ");
        nextnumber = keyboard.nextInt();

        while (nextnumber != 0) 
        {
            if (i%2 == 0) 
            {
                multiplication = multiplication * nextnumber;
            }
            i++;
            System.out.print("Introduce the next number: ");
            nextnumber = keyboard.nextInt();

        }
        keyboard.close();
        System.out.printf("The result of multiplying the numbers in even positions is %d", multiplication);
    }

}