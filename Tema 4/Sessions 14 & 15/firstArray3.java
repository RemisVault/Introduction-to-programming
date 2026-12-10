public class firstArray3
{

    public static double avg (int [] v)
    {
        double average = 0;
                for (int i = 0; i < v.length; i++) 
            {

                average += v[i];
            }
            average /= v.length;
        return average;
    }
    
    
    public static void main(String[]args) 
    {
        int [] v = {5, 4, 3, 9, 0, 7};
        System.out.printf("The average is: %.2f%n", avg(v));
    }

}