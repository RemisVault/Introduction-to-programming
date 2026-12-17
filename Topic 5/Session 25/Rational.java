public class Rational 
{
    
    private int den;
    private int num;

    public int getNum() 
    {

        return num;

    }
    
    public int getDen() 
    {

        return den;

    }

    public void setNum(int num) 
    {

        this.num = num;

    }

    public void setDen(int den) 
    {
        if (den != 0) 
        {

        this.den = den;
        
        }

    }

    public Rational() 
    {

        this.num = 0;
        this.den = 1;

    }

    public Rational(int num) 
    {

        this();
        setNum(num);

    }

    public Rational(int num, int den) 
    {

        this();
        setNum(num);
        setDen(den);

    }

    public Rational(Rational other) 
    {
        this();
        if (other != null)
        {
            this.num = other.num;
            this.den = other.den;
        }

    }
    public Rational add(Rational other)
    {
        return new Rational(this.num * other.den + other.num * this.den,
                            this.den * other.den);
    }

    public Rational subtract(Rational other)
    {
        return new Rational(this.num * other.den - other.num * this.den,
                            this.den * other.den);
    }

    public Rational multiply(Rational other)
    {
        return new Rational(this.num * other.num,
                            this.den * other.den);
    }

    public Rational div(Rational other)
    {
        if (other.num == 0)
        {
            return null;
        }

        return new Rational(this.num * other.den,
                            this.den * other.num);
    }

    public String toString() 
    {

        return String.format("%d/%d", this.num, this.den);

    }
}
