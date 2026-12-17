import java.util.Random;

public class Lottery 
{

    private int [] lottery = new int [6];
    Random random = new Random();
    private boolean repeated = false;

    public Lottery() 
    {
        for (int i = 0; i < lottery.length; i++)
        {
            do
            {
                repeated = false;
                lottery[i] = random.nextInt(49) + 1;

                for (int j = 0; j < i; j++)
                {
                    if (lottery[j] == lottery[i])
                    {

                        repeated = true;
                        break;
                        
                    }
                }

            } while (repeated);
    }

    }

    public String toString()
    {

        String result = " ";

        for (int i = 0; i<lottery.length;i++) 
            {
                
                result += lottery[i] + " ";

            }
        return result;

    }
}