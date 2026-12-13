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

        int dotProduct = 0;

        for (int i = 0; i < x.length; i++)
            dotProduct += x[i] * y[i];

        System.out.printf("The dot product is %d%n", dotProduct);

        if (dotProduct == 0)
            System.out.println("The two vectors are orthogonal");
        else
            System.out.println("The two vectors are not orthogonal");

        keyboard.close();
    }
}