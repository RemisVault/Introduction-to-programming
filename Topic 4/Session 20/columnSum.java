import java.util.Scanner;

public class columnSum 
{

    public static int [][] matrix (Scanner keyboard) 
    {
        int x, y;
        do 
        {
            System.out.print("Introduce value x of the matrix: ");
            x = keyboard.nextInt();
        } while (x<=0);

        do 
        {
            System.out.print("Introduce value y of the matrix: ");
            y = keyboard.nextInt();
        } while (y<=0);

        int [][] m = new int [x][y];
        for (int i= 0; i<x; i++) 
            {
                for (int j=0; j<y;j++) 
                {

                System.out.printf("Introduce value M[%d][%d]", i, j);
                m[i][j] = keyboard.nextInt();   

                }

            }
        return m;

    }

    public static void sumColumns (int [][] m)
    {
        int [] c = new int [m[0].length];
        for (int j=0;j<m[0].length;j++) 
            {

                for (int i = 0; i<m.length;i++) 
                {
                    
                    c[j] += m[i][j];

                }
            System.out.printf("%d ", c[j]);

            }
    }




    public static void main(String[] args) 
    {

        Scanner keyboard = new Scanner(System.in);
        int [][] matrix = matrix(keyboard);
        sumColumns(matrix);

    }

}