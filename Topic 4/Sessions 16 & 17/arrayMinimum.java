import java.util.Scanner;

public class arrayMinimum
{

    public static int [] readIntArray (Scanner keyboard) 
    {

        int size;
        System.out.print("Introduce the size of the array: ");
        size = keyboard.nextInt();
        if (size <= 0) {return null;}
        int [] v = new int [size];
        for (int i = 0; i < v.length; i++) 
            {

                System.out.printf("Introduce value number %d of the array: ", i);
                v[i] = keyboard.nextInt();

            }
        return v;
    }
    
    public static void main(String[] args) 
    {
    
        Scanner keyboard = new Scanner(System.in);
        int [] x = readIntArray(keyboard);
        if (x == null) 
            {
                
                System.out.print("The size of the array cannot be 0 or smaller");
                return;

            }
        int minimum = x[0];
        for (int i = 1; i < x.length;i++) 
            {

                if (x[i] < minimum) 
                    {
                        minimum = x[i];
                    }

            }
        System.out.printf("The minimum value of the array is: %d", minimum);
        keyboard.close();
    }

}