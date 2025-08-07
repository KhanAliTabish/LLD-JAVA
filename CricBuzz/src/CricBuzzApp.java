public class CricBuzzApp {
    public static void main(String[] args) throws Exception {
        Player p1 = new Player("Ali");
        Player p2 = new Player("Tabish");

        Player p4 = new Player("Hayat");
        Player p3 = new Player("Yasir");

        Team team1 = new Team("India");
        Team team2 = new Team("Aus");

        team1.addPlayer(p1);
        team1.addPlayer(p2);
        team2.addPlayer(p3);
        team2.addPlayer(p4);

        IObserver audience1 = new AudienceUser("audience1");
        IObserver audience2 = new AudienceUser("audience2");

         Match match = new Match(MatchType.T20, team1, team2);
         match.addObserver(audience2); match.addObserver(audience1);
         match.startMatch();        
    }
}
