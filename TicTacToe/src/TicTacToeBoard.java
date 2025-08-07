public class TicTacToeBoard implements IGameBoardFeatures {

    private final int boardSize;
    private final Symbol[][] board;
    private GameState state;
    private int moves;

    public TicTacToeBoard(int boardSize){
        this.boardSize = boardSize;
        this.board = new Symbol[boardSize][boardSize];
        this.state = GameState.ONGOING;
        this.moves = 0;
    }

    @Override
    public void initializeBoard() {
        for(int i =0; i< boardSize;i++){
            for(int j =0; j< boardSize;j++){
                board[i][j] = Symbol.START;
            }
        }
    }

    @Override
    public void displayBoard() {
        for(int i =0; i< boardSize;i++){
            for(int j =0; j< boardSize;j++){
                System.out.print(""+board[i][j].getValue());
            }
            System.out.println();
        }
    }
    

    public int getBoardSize() {
      return this.boardSize;
    }
    

    public Symbol[][] getBoard() {
      return this.board;
    }
    public void setBoardBlock(Symbol symbol, int r, int c) {
      this.board[r][c] =symbol;
    }

    public GameState getState() {
      return this.state;
    }
    public void setState(GameState value) {
      this.state = value;
    }

    public int getMoves() {
      return this.moves;
    }
    public void incrementMoves() {
      this.moves++;
    }
}
