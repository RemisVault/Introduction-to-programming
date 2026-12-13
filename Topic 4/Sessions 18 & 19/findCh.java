import java.util.Scanner;

public class findCh 
{

    public static boolean chCheck (String word) 
    {
        for (int i = 0; i < word.length()-1; i++)
            {
                if (word.charAt(i) == 'c' && word.charAt(i+1) == 'h') 
                    {
                        return true;
                    } 
                }
        return false;

    }
    
    public static void main (String[]args) 
    {

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Introduce a word: ");
        String word = keyboard.next();
        keyboard.close();

        if (chCheck(word) == true) 
            {

                System.out.printf("The word %s contains the substring ch.", word);

            } else 
                {

                    System.out.printf("The word %s does NOT contain the substring ch.", word);

                }
    }


}