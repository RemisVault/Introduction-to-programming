public class RectangleTest 
{

    public static void main (String[]args) 
    {

        rectangle r1, r2;

        r1 = new rectangle();
        r2 = new rectangle();

        r1.setX(2);
        r1.setY(2);
        r1.setBase(3);
        r1.setHeight(5);

        r2.setX(4);
        r2.setY(4);
        r2.setBase(5);
        r2.setHeight(10);

        System.out.printf("R1: X = %d, Y = %d. base = %d, height = %d, perimeter = %d, area = %d\n",
                r1.getX(), r1.getY(), r1.getBase(), r1.getHeight(), r1.calculatePerimeter(), r1.calculateArea());
        System.out.printf("R2: X = %d, Y = %d. base = %d, height = %d, perimeter = %d, area = %d\n",
                r2.getX(), r2.getY(), r2.getBase(), r2.getHeight(), r2.calculatePerimeter(), r2.calculateArea());
        
        

    }

}