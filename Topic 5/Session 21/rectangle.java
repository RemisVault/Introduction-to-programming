public class rectangle 
{

    private int x, y, base, height;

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
}