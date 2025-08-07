
import java.util.UUID;

public class Player {
    private final String playerId;
    private String name;
    private Symbol symbol;
    private Statistics stats;

    public Player(String name, Symbol symbol){
        playerId = UUID.randomUUID().toString();
        this.name = name;
        this.symbol = symbol;
        stats = new Statistics(0,0,0);
    }

    public String getPlayerId() {
      return this.playerId;
    }

    public String getName() {
      return this.name;
    }
    public void setName(String value) {
      this.name = value;
    }

    public Statistics getStats() {
      return this.stats;
    }
    public void setStats(Statistics value) {
      this.stats = value;
    }

    public Symbol getSymbol() {
      return this.symbol;
    }
    public void setSymbol(Symbol value) {
      this.symbol = value;
    }

    public int getPosition() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPosition'");
    }

    public void setPosition(int newPosition) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setPosition'");
    }
}
