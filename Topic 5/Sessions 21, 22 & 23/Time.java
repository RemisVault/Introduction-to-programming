public class Time 
{

    private int hour;
    private int minutes;
    private int seconds;

    public int getHour() 
    {

        return hour;

    }

    public int getMinutes() 
    {

        return minutes;

    }

    public int getSeconds() 
    {

        return seconds;

    }

    public void setHour(int hour) 
    {
        if (0 <= hour && hour < 24)
            {
                this.hour = hour;
            }

    }

    public void setMinutes(int minutes) 
    {
        if (0 <= minutes && minutes < 60) 
            {
                this.minutes = minutes;
            }
    }

    public void setSeconds(int seconds) 
    {
        if (0 <= seconds && seconds < 60) 
            {
                this.seconds = seconds;
            }

    }

    public int secondsFromMidnight() 
    {

        return seconds + minutes * 60 + hour * 3600;

    }

    public Time() 
    {

        this.hour = 0;
        this.minutes = 0;
        this.seconds = 0;

    }

    public Time (int hour, int minutes, int seconds)
    {

        setHour(hour);
        setMinutes(minutes);
        setSeconds(seconds);

    }

    public Time(Time other) 
    {

        if (other != null) 
            {
                this.hour = other.hour;
                this.minutes = other.minutes;
                this.seconds = other.seconds;
            }

    }

    public Time(int hour) 
    {

        this();
        setHour(hour);

    }
    /**    
     * Compares two instances of an object
     * @param obj
     * @return true/false 
     */
    public boolean equals(Object obj) 
    {

        if (obj instanceof Time) 
            {
                Time other = (Time)obj;
                return this.hour == other.hour
                    && this.minutes == other.minutes
                    && this.seconds == other.seconds;

            } else {return false;}

    }

    public String toString() 
    {

        return String.format("%d:%d:%d", hour, minutes, seconds);

    }

}
