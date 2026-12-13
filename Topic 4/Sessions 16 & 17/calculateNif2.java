import java.util.Scanner;

public class calculateNif2
{

    public static char nifLetter (String DNI) 
    {

        int value = Integer.parseInt(DNI) % 23;
        String letters = "TRWAGMYFPDXBNJZSQVHLCKE";
        char letter;
        letter = letters.charAt(value);
        return letter;
    }
    
    
    public static void main(String[] args) 
    {


        Scanner keyboard = new Scanner(System.in);
        System.out.print("Introduce the eight numbers oy your ID: ");
        String DNI = keyboard.nextLine();

        System.out.print("The letter is " + nifLetter(DNI));
        keyboard.close();
    }

}