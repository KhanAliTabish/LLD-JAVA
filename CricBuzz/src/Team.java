
import java.util.LinkedList;
import java.util.List;

public class Team {
    private String name;
    private List<Player> players;

    public Team(String name){
        this.name = name;
        this.players = new LinkedList<>();
    }

    

    public String getName() {
      return this.name;
    }
    public void setName(String value) {
      this.name = value;
    }

    public List<Player> getPlayers() {
      return this.players;
    }
    public void setPlayers(List<Player> value) {
      this.players = value;
    }

    public void addPlayer(Player p){
        players.add(p);
    }
}
