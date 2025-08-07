public class SnakeAndLadder {
    public static void main(String[] args) throws Exception {
        Player p1 = new Player("Ali");
        Player p2 = new Player("Hayat");
        Player p3 = new Player("Yasir");
        Player p4 = new Player("Sadiq");

        SnakeAndLadderFeatures snakeLadderGame = new SnakeAndLadderFeatures(100, 5 ,5);
        snakeLadderGame.addPlayer(p1);
        snakeLadderGame.addPlayer(p2);
        snakeLadderGame.addPlayer(p3);
        snakeLadderGame.addPlayer(p4);
        snakeLadderGame.getGameBoard().initializeBoard();
        snakeLadderGame.getGameBoard().displayBoard();

        snakeLadderGame.simulateGame();
    }
}
