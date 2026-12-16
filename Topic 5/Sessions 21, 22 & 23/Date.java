/**
 * Class that represents a date.
 */
public class Date
{
    /** The day of the date. */
    private int day;
    /** The month of the date. */
    private int month;
    /** The year of the date. */
    private int year;

    /**
     * Returns the year of the date.
     * @return the year
     */
    public int getYear()
    {
        return year;
    }

    /**
     * Changes the year of the date if it is valid.
     * @param year the new year
     */
    public void setYear(int year)
    {
        if (0 < year && year <= 9999)
        {
            this.year = year;
        }
    }

    /**
     * Returns the month of the date.
     * @return the month
     */
    public int getMonth()
    {
        return month;
    }

    /**
     * Changes the month of the date if it is valid.
     * @param month the new month
     */
    public void setMonth(int month)
    {
        if (month > 0 && month <= 12)
        {
            this.month = month;
        }
    }

    /**
     * Returns the day of the date.
     * @return the day
     */
    public int getDay()
    {
        return day;
    }

    /**
     * Changes the day of the date if it is valid.
     * @param day the new day
     */
    public void setDay(int day)
    {
        if (0 < day && day <= 31)
        {
            this.day = day;
        }
    }

    /**
     * Creates a date with a day, month and year.
     * @param day the day of the date
     * @param month the month of the date
     * @param year the year of the date
     */
    public Date(int day, int month, int year)
    {
        this();
        setDay(day);
        setMonth(month);
        setYear(year);
    }

    /**
     * Creates a default date.
     */
    public Date()
    {
        setDay(1);
        setMonth(1);
        setYear(1);
    }

    /**
     * Creates a copy of another date.
     * @param other the date to copy
     */
    public Date(Date other)
    {
        if (other != null)
        {
            this.day = other.day;
            this.month = other.month;
            this.year = other.year;
        }
    }

    /**
     * Creates a date with the given year.
     * @param year the year of the date
     */
    public Date(int year)
    {
        this();
        setYear(year);
    }

    /**
     * Checks if this date is earlier than another date.
     * @param other the date to compare with
     * @return true if this date is earlier, false otherwise
     */
    public boolean isEarlier(Date other)
    {
        if (other == null)
            return false;

        if (this.year < other.year)
        {
            return true;
        }
        else if (this.year == other.year && this.month < other.month)
        {
            return true;
        }
        else if (this.year == other.year && this.month == other.month && this.day < other.day)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    /**
     * Checks if two dates have the same values.
     * @param obj the object to compare with
     * @return true if the dates are equal, false otherwise
     */
    public boolean equals(Object obj)
    {
        if (obj instanceof Date)
        {
            Date other = (Date) obj;
            return this.year == other.year
                && this.month == other.month
                && this.day == other.day;
        }
        else
        {
            return false;
        }
    }

    /**
     * Returns the date in the format mm/dd/yyyy.
     * @return the date as a String
     */
    public String toString()
    {
        return String.format("%02d/%02d/%04d", month, day, year);
    }
}