import java.util.Scanner;

public class firstArray5 
{
        public static int [] readIntArray(Scanner keyboard)
    {
        System.out.print("Introduce the size of the array: ");
        int size = keyboard.nextInt();
        if (size <= 0) {return null;}
        int [] v = new int[size];
        for (int i = 0; i<v.length; i++) 
            {
                System.out.printf("Introduce value %d: ", i);
                v[i] = keyboard.nextInt();
            }
        return v;
    }
    public static void main(String []args) 
    {
        int j = 0;
        Scanner keyboard = new Scanner(System.in);
        int [] v = readIntArray(keyboard);
        if (v == null) 
        {
            System.out.println("Array is not valid");
            keyboard.close();
            return;
        }
        for (int i = 0;i<v.length-1;i++) 
            {
                if (v[i]<v[i+1] && v[i]%7==0 ) {j++;}
            }
        System.out.printf("There are %d numbers smaller than the next one and multiples of 7", j);
        keyboard.close();
    }

}