import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;


public class SnakeAndLadderFeatures implements  IBoardFeatures {

    private final SnakeAndLadderBoard gameBoard;
    private final Queue<Player> players ;
    private final Queue<Player> winners;

    public SnakeAndLadderFeatures(int size, int numLadders, int numSnakes) {
        gameBoard = new SnakeAndLadderBoard(size, numLadders, numSnakes);
        this.players = new LinkedList<>();
        this.winners = new LinkedList<>();
    }

    public void addPlayer(Player p){
        players.offer(p);
    }

    @Override
    public void judge() {
        //not required as last position is winning stage
    }

    @Override
    public void announceTurn(Player p) {
         System.out.println("Player : "+p.getName()+" turn!");
    }

    @Override
    public int makeChoice(Player p) {
        int diceRoll = new Random().nextInt(6) +1;
         System.out.println("Player : "+p.getName()+" rolled -> "+diceRoll);
        return diceRoll;
    }

    @Override
    public boolean isValidChoice(int choice) {
        return true;
    }

    @Override
    public void makeChanges(int choice, Player p) {
        Cell[] board = gameBoard.getBoard();
        int size = gameBoard.getSize();
        int currentPosition = p.getPosition();
        int newPosition = (currentPosition + choice) >= size ? currentPosition : (currentPosition + choice);
        if(board[newPosition].IsLadder() || board[newPosition].IsSnake() ){
            newPosition = board[newPosition].getFinalPosition();
        }
        p.setPosition(newPosition);
    }

     private void announceWinners(Queue<Player> winners) {
         System.out.println("Announcing Winners!");
         int numWinners = winners.size();
         for(int i=1;i<=numWinners;i++){
            Player winner = winners.poll();
            System.out.println("Player : "+winner.getName()+" won by securing position ->"+i);
         }
    }

    @Override
    public void simulateGame() {
        int size = gameBoard.getSize();
        while(players.size() > 1){
            Player curPlayer = players.poll();
            announceTurn(curPlayer);

            int choice = makeChoice(curPlayer);
            makeChanges(choice, curPlayer);
            if(curPlayer.getPosition() == size-1){
                winners.offer(curPlayer);
            }else{
                players.offer(curPlayer);
            }
        }
        announceWinners(winners);
        
    }
    

    public SnakeAndLadderBoard getGameBoard() {
      return this.gameBoard;
    }
   
}
