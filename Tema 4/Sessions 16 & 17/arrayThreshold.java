import java.util.Scanner;

public class arrayThreshold
{

    public static double [] readDoubleArray (Scanner keyboard) 
    {

        int size;
        System.out.print("Introduce the size of the array: ");
        size = keyboard.nextInt();
        if (size <= 0) {return null;}
        double [] v = new double [size];
        for (int i = 0; i < v.length; i++) 
            {

                System.out.printf("Introduce value number %d of the array: ", i);
                v[i] = keyboard.nextDouble();

            }
        return v;
    }
    
    public static void main(String[] args) 
    {
    
        Scanner keyboard = new Scanner(System.in);
        double [] x = readDoubleArray(keyboard);
        if (x == null) 
            {
                
                System.out.print("The size of the array cannot be 0 or smaller");
                return;

            }
        int greater = 0;
        System.out.print("Introduce the value of the threshold: ");
        double threshold = keyboard.nextDouble();
        for (int i = 0; i < x.length; i++) 
            {

                if (x[i] > threshold) 
                    {
                        greater++;
                    }
            } 

                System.out.printf("Items above the threshold: %d", greater);


    }

}