

public class TicTacToe {
    public static void main(String[] args) throws Exception {
        Player p1 = new Player("Ali", Symbol.O);
        Player p2 = new Player("Hayat", Symbol.X);

        TicTactToeBoardFeatures ticTacToeGame = new TicTactToeBoardFeatures(3);
        ticTacToeGame.addPlayer(p1);
        ticTacToeGame.addPlayer(p2);
        ticTacToeGame.getGameBoard().initializeBoard();
        ticTacToeGame.getGameBoard().displayBoard();

        ticTacToeGame.simulateGame();
    }
}
