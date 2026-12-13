import java.util.Scanner;

public class firstArray4
{

    public static double [] readDoubleArray(Scanner keyboard)
    {
        System.out.print("Introduce the size of the array: ");
        int size = keyboard.nextInt();
        double [] v = new double[size];
        for (int i = 0; i<v.length; i++) 
            {
                System.out.printf("Introduce value %d: ", i);
                v[i] = keyboard.nextDouble();
            }
        return v;
    }

    public static void main(String[]args) 
    {
        int j = 0;
        Scanner keyboard = new Scanner(System.in);
        double[] v = readDoubleArray(keyboard);
        for (int i = 0;i<v.length-1;i++) 
            {
                if (v[i] < v[i+1]) 
                    {
                        j++;
                    }   

            }
        System.out.printf("There are %d components smaller than the next one", j);
    }
}