public class MatchRuleFactory {
    public static IMatchRules getRules(MatchType type){
        switch (type) {
            case MatchType.T20: return new T20Rules();
            case MatchType.TEST: return new TestRules();
            case MatchType.ODI:
            default:
                return  new ODIRules();
        }
    }
}
