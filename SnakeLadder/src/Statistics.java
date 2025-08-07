public class Statistics {
    private int wins;
    private int losses;
    private int draws;

    public Statistics(int wins, int losses, int draws){
        this.wins = wins;
        this.losses = losses;
        this.draws = draws;
    }

    public int getWins() {
      return this.wins;
    }
    public void setWins(int value) {
      this.wins = value;
    }

    public int getLosses() {
      return this.losses;
    }
    public void setLosses(int value) {
      this.losses = value;
    }

    public int getDraws() {
      return this.draws;
    }
    public void setDraws(int value) {
      this.draws = value;
    }
}
