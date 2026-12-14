import java.util.Scanner;

public class squareStringMatrix 
{

    public static char [][] matrix (Scanner keyboard) 
    {

        int x, y;
        do 
        {

            System.out.print("Introduce the number of rows of the matrix: ");
            x = keyboard.nextInt();
            System.out.print("Introduce the number of columns of the matrix: ");
            y = keyboard.nextInt();

        } while (x !=y || ((x<= 0 || y<0)));

        char [][] w = new char [x][y];
        for (int i = 0; i<w.length;i++) 
            {

                for (int j = 0; j<w[0].length; j++) 
                    {

                        System.out.printf("Introduce a value for M[%d][%d]: ", i, j);
                        w[i][j] = keyboard.next().charAt(0);

                    }

            }
        return w;
    }

    public static void wordOut(char [][] w, Scanner keyboard)
    {
        char letter;
        System.out.print("Introduce the letter you want to eliminate from the matrix: ");
        letter = keyboard.next().charAt(0);

        for (int i = 0; i<w.length;i++) 
            {

                for (int j = 0; j<w[0].length; j++) 
                    {

                        if ((i == j || i + j == w.length-1) && w[i][j] == letter) 
                            {
                                w[i][j] = '-'  ;
                            }
                    System.out.printf("%c ", w[i][j]);    
                    }
                System.out.println();

            }

    }
    
    public static void main (String[]args) 
    {

        Scanner keyboard = new Scanner(System.in);
        char [][] matrix = matrix(keyboard);
        wordOut(matrix, keyboard);


    }

}