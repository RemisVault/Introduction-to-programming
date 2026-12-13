import java.util.Scanner;

public class compareStrings 
{
    public static boolean compare (String word1, String word2) 
    {

        if (word1.length() != word2.length())
        {
            return false;
        } else 
            {
                for (int i = 0; i <word1.length(); i++)
                {
                    if (word1.charAt(i) != word2.charAt(i)) 
                        {

                            return false;
                            
                        }
                }

            }
        return true;

    }
    public static void main(String[] args) 
    {
        
    
        Scanner keyboard = new Scanner(System.in);
        String word1;
        String word2;
        
        System.out.print("Introduce the first string: ");
        word1 = keyboard.nextLine();
        System.out.print("Introduce the second string: ");
        word2 = keyboard.nextLine();
        keyboard.close();
        if (compare(word1, word2) == false) 
            {
                System.out.print("Both strings are NOT the same");
            } else 
                {

                    System.out.print("Both strings are the same");

                }

    }

}
