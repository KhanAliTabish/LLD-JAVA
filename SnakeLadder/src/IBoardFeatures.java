public interface IBoardFeatures {
    void judge();
    void announceTurn(Player p);
    int makeChoice(Player p);
    boolean isValidChoice(int choice);
    void makeChanges(int choice, Player p);
    void simulateGame();
}
