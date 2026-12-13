import java.util.Scanner;

public class stringArray 
{

    public static String longest(Scanner keyboard)
    {
        String longest;
        String [] o = new String[5];
        for (int i=0; i <o.length;i++) 
            {

                System.out.printf("Introduce object %d: ", i);
                o[i] = keyboard.next();

            }
        longest = o[0];
        for (int i=0; i <o.length-1;i++) 
            {
                if (longest.length() < o[i+1].length()) 
                    {
                        longest = o[i+1];
                    }
            }
        
        return longest;
    }

    
    public static void main(String[] args) 
    {
    
        Scanner keyboard = new Scanner(System.in);
        System.out.print("The longest string in the array is " + longest(keyboard));
    }

}
