import java.util.Scanner;

public class AscendingAsterisk
{

    public static void main (String[]args)
    {

        System.out.print("Introduce a number: ");
        Scanner keyboard = new Scanner(System.in);
        int n = keyboard.nextInt();
        keyboard.close();

        for (int i=1; i<=n; i++) 
            {
                int p = 1;
                while (p <= i) 
                {

                    System.out.print("*");
                    p++;
                }
                System.out.println();

            }

    }

}