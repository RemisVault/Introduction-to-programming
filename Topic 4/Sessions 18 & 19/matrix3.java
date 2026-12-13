import java.util.Scanner;

public class matrix3 
{
    public static int [][] readIntMatrix (Scanner keyboard) 
    {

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
            return matrix; 
    }

    public static void printIntMatrix(int [][] matrix) 
    {

        for (int i = 0; i < matrix.length;i++) 
            {

                for (int j = 0; j < matrix[0].length; j++)
                    {
                        System.out.print(matrix[i][j] + " ");
                        
                    }
                System.out.println();

            }

    }

    public static void printArrayBackwards(int [][] matrix)
    {

        for (int i = matrix.length-1; i >=0; i--) 
            {

                for (int j = matrix[0].length-1; j >=0; j--)
                    {

                        System.out.print(matrix[i][j] + " ");

                    }
                System.out.println();

            }

    }
    
    public static void main(String[] args) 
    {
    
        Scanner keyboard = new Scanner(System.in);
        int [][] values = readIntMatrix(keyboard);
        printIntMatrix(values);
        printArrayBackwards(values);
        keyboard.close();
    }


}
