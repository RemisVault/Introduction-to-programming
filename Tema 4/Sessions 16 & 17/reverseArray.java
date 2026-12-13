import java.util.Scanner;

public class reverseArray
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

    public static double [] reverseDoubleArray (double [] x) 
    {

        int size = x.length;
        double [] r = new double[size];
        int j=0;
        for (int i = size -1; i >= 0; i--) 
            {
                r[j] = x[i];
                j++;
            }
        return r;

    }
    
    public static void main(String[] args) 
    {
        Scanner keyboard = new Scanner(System.in);
        double [] x = readDoubleArray(keyboard);
        if (x.length<=0)
        {

            System.out.print("The size of the array must be greater than 0");
            return;

        }
        double [] j = reverseDoubleArray(x);
        System.out.print("The values of the first array are: { ");
        for (int i = 0; i < x.length; i++) 
            {

                System.out.printf("%.2f ", x[i]);

            }
        System.out.println("}");
                System.out.print("The values of the reversed array are: { ");
        for (int i = 0; i < j.length; i++) 
            {

                System.out.printf("%.2f ", j[i]);

            }
        System.out.println("}");
    }

}