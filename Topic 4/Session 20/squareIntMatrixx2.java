import java.util.Scanner;

public class squareIntMatrixx2 
{
    public static int [][] matrix (Scanner keyboard) 
    {

        int x, y;
        do 
        {

            System.out.print("Introduce the number of rows of the matrix: ");
            x = keyboard.nextInt();
            System.out.print("Introduce the number of columns of the matrix: ");
            y = keyboard.nextInt();

        } while (x !=y || ((x<= 0 || y<0)));

        int [][] w = new int [x][y];
        for (int i = 0; i<w.length;i++) 
            {

                for (int j = 0; j<w[0].length; j++) 
                    {

                        System.out.printf("Introduce a value for M[%d][%d]: ", i, j);
                        w[i][j] = keyboard.nextInt();

                    }

            }
        return w;
    }

        public static void transpose (int [][] w) 
    {
        for (int i = 0; i<w[0].length;i++) 
            {

                for (int j = i+1; j<w.length; j++) 
                    {

                        int temp = w[i][j];
                        w[i][j] = w[j][i];
                        w[j][i] = temp;

                    }
                
            }
        for (int s = 0; s<w.length;s++) 
                    {
                    for (int d = 0; d<w[0].length; d++) 
                        {

                            System.out.printf("%d ", w[s][d]);

                        }
                    System.out.println();
                    }
    }

    public static void main(String[] args) 
    {
        
        Scanner keyboard = new Scanner(System.in);
        int [][] matrix = matrix(keyboard);
        transpose(matrix);
    }

}
