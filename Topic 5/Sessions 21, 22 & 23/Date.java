public class Date 
{

    private int day;
    private int month;
    private int year;

    public int getYear() 
    {

        return year;

    }

    public void setYear(int year) 
    {

        if (0 < year && year <= 9999) 
            {

                this.year = year;

            }

    } 

    public int getMonth() 
    {

        return month;

    }

    public void setMonth(int month) 
    {
        if (month > 0 && month <=12)
        {
            
            this.month = month;
        
        }

    }

    public int getDay() 
    {

        return day;

    }

    public void setDay(int day) 
    {

        if (0 < day && day <=31) 
            {

                this.day = day;

            }

    }

    public Date (int day, int month, int year) 
    {

        this();
        setDay(day);
        setMonth(month);
        setYear(year);


    }

    public Date() 
    {

        setDay(1);
        setMonth(1);
        setYear(1);

    }

    public Date (Date other) 
    {

        if (other != null) 
            {

                this.day = other.day;
                this.month = other.month;
                this.year = other.year;

            }

    }

    public Date (int year) 
    {

        this();
        setYear(year);

    }

    public boolean isEarlier(Date other) 
    {
        if (other == null)
        return false;

        if (this.year < other.year) 
            {

                return true;

            } else if (this.year == other.year && this.month < other.month)
                {

                    return true;

                } else if (this.year == other.year && this.month == other.month && this.day < other.day) 
                    {

                        return true;

                    } else {return false;}

    }

    public boolean equals(Object obj) 
    {

        if (obj instanceof Date) 
            {
                Date other = (Date) obj;
                return this.year == other.year
                && this.month == other.month
                && this.day == other.day;

            } else 
             {

                return false;

             }

    }

    public String toString() 
    {

        return String.format("%02d/%02d/%04d", day, month, year);

    }

}