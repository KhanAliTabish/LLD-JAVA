public class SplitStrategyFactory {
    

    public static ISplitStrategy getStrategy(ExpenseType type){
        switch (type) {
            case ExpenseType.EXACT: 
                return new ExactSplitStrategy();
            case ExpenseType.PERCENTAGE:
                return new PercentageSplitStrategy();
            case ExpenseType.EQUAL:  
            default:
                return new EqualSplitStrategy();
        }

    }
}
