public class RectangleTest 
{

    public static void main (String[]args) 
    {

        rectangle r1, r2, r3, r4;

        r1 = new rectangle(2, 2, 4, 5);
        r2 = new rectangle(3, 6);
        r3 = new rectangle(r2);
        r4 = new rectangle();

        

        System.out.printf("R1: X = %d, Y = %d. base = %d, height = %d, perimeter = %d, area = %d\n",
                r1.getX(), r1.getY(), r1.getBase(), r1.getHeight(), r1.calculatePerimeter(), r1.calculateArea());
        System.out.printf("R2: X = %d, Y = %d. base = %d, height = %d, perimeter = %d, area = %d\n",
                r2.getX(), r2.getY(), r2.getBase(), r2.getHeight(), r2.calculatePerimeter(), r2.calculateArea());
        System.out.printf("R3: X = %d, Y = %d. base = %d, height = %d, perimeter = %d, area = %d\n",
                r3.getX(), r3.getY(), r3.getBase(), r3.getHeight(), r3.calculatePerimeter(), r3.calculateArea());
        System.out.printf("R4: X = %d, Y = %d. base = %d, height = %d, perimeter = %d, area = %d\n",
                r4.getX(), r4.getY(), r4.getBase(), r4.getHeight(), r4.calculatePerimeter(), r4.calculateArea());
        System.out.printf("%b\n", r2.equals(r3));
        System.out.printf("%b\n", r1.equals(r3));
        System.out.printf("%s\n", r1);
        
    }

}