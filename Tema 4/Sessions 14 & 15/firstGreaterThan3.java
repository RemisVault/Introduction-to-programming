import java.util.Scanner;

public class firstGreaterThan3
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

    public static int index (double [] x) 
    {

        int cursor = -1;
            for (int i = 0; i < x.length-1; i++) 
                {

                    if (x[i] > x[i+1])
                    {

                        cursor = i;
                        break;

                    }

                }
            return cursor;

    }
    
    public static void main(String[] args) 
    {
    
        Scanner keyboard = new Scanner(System.in);
        double [] x = readDoubleArray(keyboard);
        if (x == null) 
        {

            System.out.print("The size of the array must be valid");
            return;
        }
        int foundindex = index(x);
        if (foundindex != -1) 
        {

            System.out.printf("The first value greater than the next one is in position %d of the array", foundindex);

        } else 
            {

                System.out.println("No value is greater than the next one");

            }
        
    }

}