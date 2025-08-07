
import java.util.Random;

public class SnakeAndLadderBoard implements IGameBoardFeatures {
    private final int size;
    private final int numSnakes;
    private final int numLadders;
    private final Cell[] board;

    public SnakeAndLadderBoard(int size, int numSnakes, int numLadders){
        this.size = Math.max(100,size);
        board = new Cell[size];
        this.numLadders = numLadders;
        this.numSnakes = numSnakes;
    }

    @Override
    public void initializeBoard() {
         for(int i=0;i<size;i++){
          board[i] = new Cell();
         }
        // populate snakes
        for(int i=0;i<numSnakes;i++){
            int head = new Random().nextInt(15, size);
            int tail = new Random().nextInt(2, head);

            board[head].setIsSnake(true);
            board[head].setFinalPosition(tail);
        }

        // populate laddter
        for(int i=0;i<numLadders;i++){
            int top = new Random().nextInt(15, size);
            int bottom = new Random().nextInt(2, top);

            board[bottom].setIsLadder(true);
            board[bottom].setFinalPosition(top);
        }
    }

    @Override
    public void displayBoard() {
        System.out.println("Displaying Not Implemented");
    }
    

    public int getSize() {
      return this.size;
    }
    

    public int getNumSnakes() {
      return this.numSnakes;
    }
    

    public int getNumLadders() {
      return this.numLadders;
    }
    

    public Cell[] getBoard() {
      return this.board;
    }
   
}
