import java.util.Scanner;

public class matrixAndCell 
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

    public static void rowsAndClumns (int [][] matrix, Scanner keyboard) 
    {

        int x;
        int y;

        do 
        {
        System.out.print("Introduce coordinate x: ");
        x = keyboard.nextInt();
        } while (x < 0 || x >=matrix.length);
        do 
        {
            System.out.print("Introduce coordinate y: ");
            y = keyboard.nextInt();
        } while (y < 0 || y >=matrix[0].length);
        int value = matrix[x][y];
        int quantity = 0;
        for (int i = 0; i<matrix.length; i++) 
            {

                if(i != x && matrix[i][y] == value) quantity++;

            }
        for (int j = 0; j<matrix[0].length;j++) 
            {

                if (j != y && matrix[x][j] == value) quantity ++;

            }
        
        System.out.printf("The value %d appears %d time/s", value, quantity);
    }
    
    
    public static void main(String[]args) 
    {

        Scanner keyboard = new Scanner(System.in);
        int [][] m = readIntMatrix(keyboard);
        rowsAndClumns(m, keyboard);
    }

}