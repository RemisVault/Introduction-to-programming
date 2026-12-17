public class ChessPlayer 
{

    private String name;
    private int age;
    private int points;
    private int K;

    /**
     * The value of K is calculated based on the parameters age and points.
     * @param name
     * @param age
     * @param points
     * 
     */
    public ChessPlayer(String name, int age, int points) 
    {

        setName(name);
        setAge(age);
        setPoints(points);

        if (this.age < 18 || this.points < 2300) 
            {

                this.K = 40;

            } else if (this.points >= 2300 && this.points < 2400) 
                {

                    this.K = 20;

                } else 
                    {
                    
                        this.K = 10;
                    
                    }

    }

    public ChessPlayer (ChessPlayer other) 
    {

        if (other != null) 
        {
            this.name = other.name;
            this.age = other.age;
            this.points = other.points;
            this.K = other.K;
        }

    }


    public String getName()
    {

        return name;

    }

    public void setName(String name) 
    {

        this.name = name;

    }

    public int getAge() 
    {

        return age;

    }

    public void setAge(int age) 
    {
        if (age >= 0) 
        {
            
            this.age = age;
        
        }

    }

    public int getPoints() 
    {

        return points;

    }

    public void setPoints(int points) 
    {

        if (points > 0) 
        {
        
            this.points = points;

        }

    }

    public int getK()
    {

        return K;

    }

    public void setK(int K) 
    {

        if (K > 0) 
            {

                this.K = K;

            }

    }

    /**    (non-Javadoc)
     * 
     * Takes an object and returns a string
     * 
     * 
     * @see java.lang.Object#toString()
     */
    public String toString() 
    {

        return String.format("Name = %s, Age = %d, Points = %d, K = %d", name, age, points, K);

    }
    /**
     * 
     * Uptates the elo of a player after a match. The parameter result shoud be;
     * Win; 1
     * Draw: 0.5
     * Loose: 0
     * 
     * 
     * @param other
     * @param result
     */
    public void updateELO(ChessPlayer other, float result) 
    {

        double a = Math.pow(10, this.points/400.0);
        double b = Math.pow(10, other.points/400.0);
        double expected = a / (a + b);

       this.points = (int)(this.points + this.K * (result - expected));

    }


}