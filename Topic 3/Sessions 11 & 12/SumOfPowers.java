import java.util.Scanner;

public class SumOfPowers 
{

    public static void main(String[] args) 
    {
        int i = 1;
        int power;
        double temppower;
        double finalvalue = 0;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Introduce a natural number: ");
        power = keyboard.nextInt();

        while (i <= power)
        {
            temppower = 1;
            int j = 1;
            while (j <= i) 
            {
                temppower = temppower * i;
                j++;
            }
            finalvalue = finalvalue + temppower;
            i++;
        }

        keyboard.close();
        System.out.printf("The final value is %f", finalvalue);
    }

}