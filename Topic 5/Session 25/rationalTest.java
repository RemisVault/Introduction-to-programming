public class rationalTest
{
    public static void main(String[] args)
    {
        Rational r1 = new Rational();
        Rational r2 = new Rational(5);
        Rational r3 = new Rational(1, 2);
        Rational r4 = new Rational(r3);
        Rational r5 = new Rational(1, 3);

        // Constructors
        System.out.println(r1); // 0/1
        System.out.println(r2); // 5/1
        System.out.println(r3); // 1/2
        System.out.println(r4); // 1/2

        // Getters
        System.out.println(r3.getNum()); // 1
        System.out.println(r3.getDen()); // 2

        // Setters
        r1.setNum(3);
        r1.setDen(4);
        System.out.println(r1); // 3/4

        // Invalid denominator
        r1.setDen(0);
        System.out.println(r1); // 3/4

        // Arithmetic operations
        System.out.println(r3.add(r5));      // 5/6
        System.out.println(r3.subtract(r5)); // 1/6
        System.out.println(r3.multiply(r5)); // 1/6
        System.out.println(r3.div(r5));      // 3/2

        // Copy independence
        r3.setNum(7);
        System.out.println(r3); // 7/2
        System.out.println(r4); // 1/2

        Rational[] v = new Rational[5];

        v[0] = new Rational(1, 2);
        v[1] = new Rational(1, 3);
        v[2] = new Rational(1, 4);
        v[3] = new Rational(1, 5);
        v[4] = new Rational(1, 6);

        Rational total = new Rational();

        for (int i = 0; i < v.length; i++)
        {
            total = total.add(v[i]);
        }

        System.out.println(total);
    }
}