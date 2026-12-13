public class firstArray2 
{

    public static void main(String[]args) 
    {
        double average = 0;
        int [] v = {5, 4, 3, 9, 0, 7};
        for (int i = 0; i < v.length; i++) 
            {

                average += v[i];
            }
        average /= v.length;
        System.out.printf("The average is: " + average);

    }

}