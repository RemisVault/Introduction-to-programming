import java.util.Scanner;

public class calculateNif 
{

    public static void main(String[] args) 
    {


        Scanner keyboard = new Scanner(System.in);
        System.out.print("Introduce the eight numbers oy your ID: ");
        String DNI = keyboard.nextLine();

        int value = Integer.parseInt(DNI) % 23;
        String letters = "TRWAGMYFPDXBNJZSQVHLCKE";
        char letter;
        if (value < 0 || value > 22) 
            {

                System.out.print("Invalid ID");

            } else 
                {

                    letter = letters.charAt(value);
                    System.out.printf("The letter is " + letter);

                }
        keyboard.close();
    }

}