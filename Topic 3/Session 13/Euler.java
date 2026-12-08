import java.util.Scanner;
public class Euler 
{

    public static void main(String[] args) 
    {
    
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Introduce a number so that we can aproximate e: ");
        int n = keyboard.nextInt();
        double result = 0;
        keyboard.close();

        for (int i = 0; i <=n; i++) 
            {
                double den = i;
                double factorial = 1;
                while (den > 0) 
                {
                    factorial *= den;
                    den--;
                }
                result += 1/factorial;
            }
        
        System.out.printf("The value of the aproximation of e is %.8f", result);


    }

}