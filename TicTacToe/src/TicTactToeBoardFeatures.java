
import java.util.*;

public class TicTactToeBoardFeatures implements IBoardFeatures {
    private final TicTacToeBoard gameBoard;
    private final Queue<Player> players ;
    private final Scanner sc;

    public TicTactToeBoardFeatures(int size){
        gameBoard = new TicTacToeBoard(size);
        players = new LinkedList<>();
        sc = new Scanner(System.in);
    }

    public void addPlayer(Player player){
        players.offer(player);
    }

    @Override
    public void judge() {
        Symbol[][] board = gameBoard.getBoard();
        int size = gameBoard.getBoardSize();
        for (int i = 0; i < size; i++) {
            boolean rowWin = true;
            boolean colWin = true;
            Symbol firstRow = board[i][0];
            Symbol firstCol = board[0][i];
                
            if (firstRow == Symbol.START) rowWin = false;
            if (firstCol == Symbol.START) colWin = false;
                
            for (int j = 1; j < size; j++) {
                if (board[i][j] != firstRow) rowWin = false;
                if (board[j][i] != firstCol) colWin = false;
            }
                
            if (rowWin || colWin) gameBoard.setState(GameState.WIN);
        }
            
            // Check diagonals
        boolean diag1Win = true;
        boolean diag2Win = true;
        Symbol firstDiag1 = board[0][0];
        Symbol firstDiag2 = board[0][size-1];
            
        if (firstDiag1 == Symbol.START) diag1Win = false;
        if (firstDiag2 == Symbol.START) diag2Win = false;
            
        for (int i = 1; i < size; i++) {
            if (board[i][i] != firstDiag1) diag1Win = false;
            if (board[i][size-1-i] != firstDiag2) diag2Win = false;
        }
            
        if (diag1Win || diag2Win) gameBoard.setState(GameState.WIN);

        if(gameBoard.getMoves() == size * size){
            gameBoard.setState(GameState.TIE);
        }
        
    }

    @Override
    public void announceTurn(Player p) {
       System.out.println("Player : "+p.getName()+" turn!");
    }

    @Override
    public int makeChoice(Player p) {
        System.out.println("Player : "+p.getName()+" Please enter row and column index 0 -> "+(gameBoard.getBoardSize()-1));
        int row = sc.nextInt();
        int col = sc.nextInt();
        return row * gameBoard.getBoardSize() + col;
    }

    @Override
    public boolean isValidChoice(int choice) {
        int boardSize = gameBoard.getBoardSize();
        int row = choice / boardSize;
        int col = choice % boardSize;
        if(row < 0 || col < 0 || row >= boardSize || col >= boardSize ){
            return false;
        }
        return gameBoard.getBoard()[row][col] == Symbol.START;
    }

    @Override
    public void makeChanges(int choice, Player p) {
        int boardSize = gameBoard.getBoardSize();
        int row = choice / boardSize;
        int col = choice % boardSize;
        gameBoard.getBoard()[row][col] = p.getSymbol();
        gameBoard.incrementMoves();
        gameBoard.displayBoard();
    }

    @Override
    public void simulateGame() {
        System.out.println(players.size());
       while(gameBoard.getState() == GameState.ONGOING){
            Player currentPlayer = players.poll();
            announceTurn(currentPlayer);
            int choice = makeChoice(currentPlayer);
            boolean valid = isValidChoice(choice);
            while(!valid){
                System.out.println("Player : "+currentPlayer.getName()+" Invalid choice entered! Please try again! ");
                choice = makeChoice(currentPlayer);
                valid = isValidChoice(choice); 
            }
            makeChanges(choice, currentPlayer);
            judge();
            if(gameBoard.getState() == GameState.WIN){
                System.out.println("Player : "+currentPlayer.getName()+" Wins the game! ");
            }else if(gameBoard.getState() == GameState.TIE){
                System.out.println("Game ended in DRAW ");
            }
            players.add(currentPlayer);
       }
    }
    

    public TicTacToeBoard getGameBoard() {
      return this.gameBoard;
    }
   
}
