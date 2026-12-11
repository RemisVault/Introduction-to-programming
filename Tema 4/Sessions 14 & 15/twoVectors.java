import java.util.Scanner;

public class twoVectors 
{

    public static int [] readIntArray(Scanner keyboard) 
    {

        int size;
        System.out.print("Introduce the size of the array: ");
        size = keyboard.nextInt();
        if (size <=0){return null;}
        int v [] = new int [size];
        for (int i=0;i<v.length;i++)
            {

                System.out.printf("Introduce value number %d: ", i);
                v[i] = keyboard.nextInt();
            }
        return v ;
    }
    
    public static void main(String[]args)
    {

        Scanner keyboard = new Scanner(System.in);
        int dotProduct = 0;
        int x [] = readIntArray(keyboard);
        int y [] = readIntArray(keyboard);
        if ((x == null || y == null) || (x.length != y.length)) 
            {

                System.out.print("Both arrays must have the same amount of values.");
                keyboard.close();
                return;
            } else 
                {
                    for (int i = 0; i<x.length; i++) 
                        {
                            int temp = x[i] * y[i];
                            dotProduct += temp;
                        }

                }
        keyboard.close();
        System.out.printf("The dot product is %d", dotProduct);
        if (dotProduct == 0) 
            {
                System.out.print("The two vectors are orthogonal");
            } else 
                {

                    System.out.print("The two vectors are NOT orthogonal");

                }

    }

}