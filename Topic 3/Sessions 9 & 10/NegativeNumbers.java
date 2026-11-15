import java.util.Scanner;
public class NegativeNumbers 
{

    public static void main(String[]args)
    
    {

        Scanner keyboard = new Scanner(System.in);
        double NegativeNumber;


        System.out.print("Introduce the first negative number of the sequence. To end the secuence introduce a positive number: ");
        NegativeNumber = keyboard.nextDouble();
        double MinValue = NegativeNumber;
        
        while (NegativeNumber < 0) 
            {
                System.out.print("Introduce the next number: ");
                NegativeNumber = keyboard.nextDouble();
                if (NegativeNumber < MinValue) 
                    {
                        MinValue = NegativeNumber;
                    }
            }
        keyboard.close();
        System.out.printf("The smallest value in the sequence was %.2f", MinValue);

    }

}