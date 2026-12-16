public class rectangle 
{

    private int x;
    private int y;
    private int base;
    private int height;

    public int getX() 
    {

        return x;
        
    }

    public void setX(int x) 
    {

                if (x>=0) 
            {

                this.x = x;

            }

    }

    public int getY()
    {

        return y;

    }

    public void setY(int y) 
    {

        if (y >=0) 
            {

                this.y = y;

            }

    }

    public int getBase() 
    {

        return base;

    }

    public void setBase(int base) 
    {

        if (base>=0) 
            {

                this.base = base;

            }

    }

    public int getHeight() 
    {

        return height;

    }

    public void setHeight(int height) 
    {

        if (height >= 0)  
            {

                this.height = height;

            }

    }

    public int calculateArea()
    {

        return base * height;

    }

    public int calculatePerimeter() 
    {

        return base + base + height + height;

    }

    public rectangle() 
    {

        this.x = 0;
        this.y = 0;
        this.base = 1;
        this.height = 1;

    }

    public rectangle(rectangle other) 
    {
        if (other != null) 
        {
            this.x = other.x;
            this.y = other.y;
            this.base = other.base;
            this.height = other.height;
        }

    }

    public rectangle(int base, int height) 
    {

        this();
        setBase(base);
        setHeight(height);

    }

    public rectangle (int x, int y, int base, int height) 
    {

        setX(x);
        setY(y);
        setBase(base);
        setHeight(height);        

    }

    public boolean equals(Object obj) 
    {

        if (obj instanceof rectangle) 
        {
            rectangle other = (rectangle) obj;
            return this.base == other.base 
                && this.height == other.height
                && this.x == other.x
                && this.y == other.y;
        } else 
            {

                return false;

            }

    }

    public String toString() 
    {

        return String.format("x = %d, y = %d, base = %d, height = %d", x, y, base, height);

    }

}