public class ScoreBoard{
    private int totalRuns = 0;
    private int wickets = 0;
    private int balls = 0;

    void addRuns(int runs) { totalRuns += runs; balls++; }

    void addWicket() { wickets++; balls++; }

    void addExtra() { totalRuns++; } // For simplicity, 1 run extra
    
    String getScore() {
        return "Score: " + totalRuns + "/" + wickets + " in " + (balls / 6)+ "." + (balls % 6) + " overs";
    }

    public int getTotalRuns() {
      return this.totalRuns;
    }
    

    public int getWickets() {
      return this.wickets;
    }
   

    public int getBalls() {
      return this.balls;
    }
    
}