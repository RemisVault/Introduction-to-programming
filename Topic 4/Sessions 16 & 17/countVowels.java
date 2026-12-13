import java.util.Scanner;

public class countVowels 
{
    public static int count (String word) 
    {
        int count = 0;
        for (int i = 0; i < word.length();i++) 
            {

                char letter = word.charAt(i);
                if (letter == 'a' ||letter == 'e' ||letter == 'i' || letter == 'o' || letter == 'u') 
                    {
                        count ++;
                    }
            }
        return count;

    }


    public static void main(String[] args) 
    {

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Introduce a word: ");
        String word = keyboard.nextLine();
        System.out.printf("The number of vowels is: %d", count(word));
    }


}
