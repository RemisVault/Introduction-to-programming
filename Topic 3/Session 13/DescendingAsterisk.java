import java.util.Scanner;

public class DescendingAsterisk
{

    public static void main (String[]args)
    {

        System.out.print("Introduce a number: ");
        Scanner keyboard = new Scanner(System.in);
        int n = keyboard.nextInt();
        keyboard.close();

        for (int i=n; i>0; i--) 
            {
                int p = i;
                while (p > 0) 
                {

                    System.out.print("*");
                    p--;
                }
                System.out.println();

            }

    }

}