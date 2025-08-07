
import java.util.*;

public class Match {
    private final MatchType type;
    private final Team team1, team2;
    private final IMatchRules rules;
    private final ScoreBoard scoreBoard1 = new ScoreBoard();
    private final ScoreBoard scoreBoard2 = new ScoreBoard();
    private final List<IObserver> observers = new LinkedList<>();

    public Match(MatchType type, Team team1, Team team2){
        this.type = type;
        this.team1 = team1;
        this.team2 = team2;
        this.rules = MatchRuleFactory.getRules(type);
    }

    public void startMatch(){
        System.out.println("Match Started: " + team1.getName() + " vs " + team2.getName() + " [" + type + "]");
        simulateInnings(team1, scoreBoard1);
        notifyObservers("End of innings 1. " + team1.getName() + " scored: " + scoreBoard1.getScore());
        simulateInnings(team2, scoreBoard2);
        notifyObservers("End of innings 2. " + team2.getName() + " scored: " + scoreBoard2.getScore());
        declareResult();

    }

    private void simulateInnings(Team battingTeam, ScoreBoard scoreBoard){
        int overs = this.rules.getOvers();
        int totalBalls = 6* overs;
        List<Player> players = battingTeam.getPlayers();
        int player[] = {0};
        for(int ball =1; ball<=totalBalls;ball++){
            BallOutcome outcome = simulateBall();
            processBall(outcome, scoreBoard, player,players);
            if(scoreBoard.getWickets() == players.size()){
                System.out.println("All out");
                scoreBoard.getScore();
                break;
            }
        }

        notifyObservers(scoreBoard.getScore());
    }

    private BallOutcome simulateBall(){
        int rand = new Random().nextInt(100);
        if (rand < 5) return BallOutcome.WIDE;
        if (rand < 10) return BallOutcome.NO_BALL;
        if (rand < 20) return BallOutcome.WICKET;
        return BallOutcome.RUN;
    }

    private void processBall(BallOutcome outcome, ScoreBoard scoreBoard, int []playerNumber, List<Player> players){
        Player currentPlayer = players.get(playerNumber[0]);
        switch(outcome){
            case BallOutcome.NO_BALL , BallOutcome.WIDE -> { 
                scoreBoard.addExtra();
                System.out.println("Player -> "+ currentPlayer.getName()+" gets extra run");
            }
          
            case BallOutcome.RUN -> {
                int runs = new Random().nextInt(7);
                scoreBoard.addRuns(runs);
                System.out.println("Player -> "+ currentPlayer.getName()+" hits: " + runs);
            }
            case BallOutcome.WICKET -> { 
                scoreBoard.addWicket();
                playerNumber[0]++;
                System.out.println("Player -> "+ currentPlayer.getName()+" is out!" );
            }
        }
    }

    public void addObserver(IObserver ob){
        observers.add(ob);
    }

    public void removeObserver(IObserver ob){
        observers.remove(ob);
    }

    public void notifyObservers(String message){
        for(IObserver ob: observers){
            ob.update(message);
        }
    }

    private void declareResult(){
        int score1 = scoreBoard1.getTotalRuns();
        int score2 = scoreBoard2.getTotalRuns();

        String result;
        if(score1 > score2){
            result = "" + team1.getName() + " won!";  
        }else if(score2 > score1){
             result = "" + team1.getName() + " won!";  
        }else{
            result = "Match tied!";
        }
        System.out.println(result);
        notifyObservers(result);
    }

}
