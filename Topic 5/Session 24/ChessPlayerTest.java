public class ChessPlayerTest 
{
    
    public static void main(String[] args) 
    {
        
        ChessPlayer ch1 = new ChessPlayer("Pedro", 22, 1800);
        ChessPlayer ch2 = new ChessPlayer("JuanManuel", 50, 2000);
        ChessPlayer ch3 = new ChessPlayer(ch1);

        System.out.println(ch1);
        System.out.println(ch2);
        System.out.println(ch3);



        ch1.updateELO(ch2, 1);
        System.out.print(ch1);

    }

}
