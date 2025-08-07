
import java.util.UUID;

public class Player {
    private final String playerId;
    private String name;
    private int position;
    private Statistics stats;

    public Player(String name){
        playerId = UUID.randomUUID().toString();
        this.name = name;
        this.position =0;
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
    public int getPosition() {
      return this.position;
    }
    public void setPosition(int value) {
      this.position = value;
    }
}
