import java.util.Scanner;

public class reverseArray2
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

    public static void reverseArray(double[] v)
    {
        int left = 0;
        int right = v.length - 1;

        while (left < right)
        {
            double temp = v[left];
            v[left] = v[right];
            v[right] = temp;

            left++;
            right--;
        }
    }


    public static void main(String[] args) 
    {

        Scanner keyboard = new Scanner(System.in);
        double[] x = readDoubleArray(keyboard);

        if (x == null)
        {
            System.out.println("The size of the array must be greater than 0.");
            keyboard.close();
            return;
        }

        System.out.print("Original array: { ");
        for (int i = 0; i < x.length; i++)
            System.out.printf("%.2f ", x[i]);
        System.out.println("}");

        reverseArray(x);

        System.out.print("Reversed array: { ");
        for (int i = 0; i < x.length; i++)
            System.out.printf("%.2f ", x[i]);
        System.out.println("}");

        keyboard.close();

    }

}