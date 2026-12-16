public class TimeTest
{
    public static void main(String[] args)
    {
        Time time1, time2, time3, time4;

        time1 = new Time();
        time2 = new Time(10);
        time3 = new Time(11, 20, 35);
        time4 = new Time(time3);

        System.out.printf("Time 1: %d:%d:%d%n",
                time1.getHour(), time1.getMinutes(), time1.getSeconds());

        System.out.printf("Time 2: %d:%d:%d%n",
                time2.getHour(), time2.getMinutes(), time2.getSeconds());

        System.out.printf("Time 3: %d:%d:%d%n",
                time3.getHour(), time3.getMinutes(), time3.getSeconds());

        System.out.printf("Time 4: %d:%d:%d%n",
                time4.getHour(), time4.getMinutes(), time4.getSeconds());

        System.out.printf("Time 4: %d seconds have passed since midnight\n",
                time4.secondsFromMidnight());
        
        System.out.printf("%b\n", time1.equals(time2));
        System.out.printf("%b\n", time3.equals(time4));
        System.out.printf("%s\n", time3);


    }
}