import java.util.Scanner;

public class EuclidAlgorithm 
{

        public static void main (String[] args) 
        {

            Scanner keyboard = new Scanner(System.in);

            int a, b, rest;
            System.out.print("To calculate the MCD ntroduce the bigger number: ");
            a = keyboard.nextInt();

            System.out.print("Now itroduce the smaller number: ");
            b = keyboard.nextInt();
            
            keyboard.close();

            int keepa = a;
            int keepb = b;

            while (b != 0) 
                {
                    rest = a % b;
                    a = b;
                    b = rest;
                }
            int lcm = (keepa * keepb) / a;
            System.out.printf("The LCM is %d", lcm);

        }

}