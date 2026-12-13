import java.util.Scanner;

public class uppercaseString 
{

    public static String uppercase (String word) 
    {

        int difference = 'a' - 'A';
        String result = "";
        for (int i = 0; i <word.length(); i++) 
        {
            char letter = word.charAt(i);
            if (word.charAt(i) >= 'a' && word.charAt(i) <= 'z')
            {
                letter -= difference;
            }
            result += letter;
        }
        return result;
    }

    public static void main(String[] args) 
    {

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Introduce a word: ");
        String word = keyboard.next();
        System.out.print(uppercase(word));
        keyboard.close();

    }

}