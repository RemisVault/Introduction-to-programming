import java.util.Scanner;

public class twoVectors2
{
    public static int[] readIntArray(Scanner keyboard)
    {
        System.out.print("Introduce the size of the array: ");
        int size = keyboard.nextInt();

        if (size <= 0)
            return null;

        int[] v = new int[size];

        for (int i = 0; i < v.length; i++)
        {
            System.out.printf("Introduce value number %d: ", i);
            v[i] = keyboard.nextInt();
        }

        return v;
    }

    public static int dotProduct (int [] x, int [] y)
    {

        int dotProduct = 0;

        for (int i = 0; i < x.length; i++)
        { 
            dotProduct += x[i] * y[i];
        }
        return dotProduct;
    }

    public static double vectorModulus (int [] v)
    {

        double modulus = 0;
        modulus = Math.sqrt(dotProduct(v, v));
        return modulus;
    }

    public static double vectorAngle(int [] x, int [] y) 
    {

        double angle = Math.acos(((double)dotProduct(x, y))/(vectorModulus(x)*vectorModulus(y)));
        return Math.toDegrees(angle);
    }
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        int[] x = readIntArray(keyboard);
        int[] y = readIntArray(keyboard);

        if (x == null || y == null || x.length != y.length)
        {
            System.out.println("Both arrays must be valid and have the same size.");
            keyboard.close();
            return;
        }

        System.out.printf("The dot product is %d%n", dotProduct(x, y));

        if (dotProduct(x, y) == 0)
            System.out.println("The two vectors are orthogonal");
        else
            System.out.println("The two vectors are not orthogonal");

        System.out.printf("The modulus of the first array is %.2f\n", vectorModulus(x));
        System.out.printf("The modulus of the second array is %.2f\n", vectorModulus(y));
        if (vectorModulus(x) == 0 || vectorModulus(y)== 0)
            {
                System.out.println("There is no angle for the two vectors");
            } else 
                {

                    System.out.printf("The angle of the two vectors is %.2f degrees", vectorAngle(x, y));

                }
        keyboard.close();
    }
}