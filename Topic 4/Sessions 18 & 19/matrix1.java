import java.util.Scanner;

public class matrix1 
{
    public static void main(String[] args) 
    {
    
        Scanner keyboard = new Scanner(System.in);
        int x, y;
        do 
        {
        System.out.print("Introduce the value of x: ");
        x = keyboard.nextInt();
        } while (x<=0);
        do 
        {
            System.out.print("Introduce the value of y: ");
            y = keyboard.nextInt();
        } while (y <=0);

        System.out.printf("The size of the matrix is %dx%d.\n", x, y);
        int [][] matrix = new int [x][y];
        for (int i = 0; i < x ;i++) 
            {

                for (int j = 0; j < y; j++)
                    {

                        System.out.printf("M[%d][%d]: ", i, j);
                        matrix [i][j] = keyboard.nextInt();
                    } 

            }
        for (int i = 0; i < matrix.length;i++) 
            {

                for (int j = 0; j < matrix[0].length; j++)
                    {
                        System.out.print(matrix[i][j] + " ");
                    }
                System.out.println();

            }
        keyboard.close();
    }


}
