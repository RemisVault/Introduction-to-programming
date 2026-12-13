import java.util.Scanner;

public class firstGreaterThan 
{

    public static double [] readDoubleArray(Scanner keyboard)
    {

        int size;
        System.out.print("State the size of the array: ");
        size = keyboard.nextInt();
        if (size <= 0) {return null;} 
        double v [] = new double[size];
        for (int i = 0; i < v.length;i++)
        {

            System.out.printf("Intoduce value %d: ", i);
            v[i] = keyboard.nextDouble();
        }
        return v;
    }
    
    public static void main(String[] args) 
    {
    
        Scanner keyboard = new Scanner(System.in);
        double [] x = readDoubleArray(keyboard);
        double greaterValue = 0;
        int j = -1;
        if (x == null) 
        {

            System.out.print("The size of the array must be valid");
            return;
        } else 
            {
                for (int i = 0; i < x.length-1; i++) 
                    {

                        if (x[i] > x[i+1])
                            {

                                greaterValue = x[i];
                                j = i;
                                break;

                            }

                    }
            }
            if (j != -1) 
            {

                System.out.printf("The first value greater than the next one is %.2f and it is in position %d of the array", greaterValue, j);

            } else 
                {

                    System.out.println("No value is greater than the next one");

                }
        
    }

}