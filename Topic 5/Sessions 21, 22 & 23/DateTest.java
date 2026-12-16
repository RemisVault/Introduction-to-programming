public class DateTest 
{
    
    public static void main(String[] args) 
    {
        
        Date date1, date2, date3, date4;

        date1 = new Date(10, 12, 2024);
        date2 = new Date();
        date3 = new Date(1);
        date4 = new Date(date1);

        System.out.printf("date1 = %d/%d/%d\n", date1.getDay(), date1.getMonth(), date1.getYear());
        System.out.printf("To string = %s\n", date1);
        if (date1.equals(date4) == true) 
            {
                System.out.println("The object is a date");
            } else 
                {

                    System.out.println("The object is NOT a date");

                }
        
        if (date1.isEarlier(date2) == true) 
            {
                System.out.println("Is earlier");
            } else 
                {

                    System.out.println("Is not earlier");

                }
        System.out.printf("date3 = %s%n", date3);


    }

}
