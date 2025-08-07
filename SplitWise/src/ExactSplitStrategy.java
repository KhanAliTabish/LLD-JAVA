import java.util.List;

public class ExactSplitStrategy implements ISplitStrategy {

    @Override
    public boolean validate(List<Split> splits, double total) {
        double amount = splits.stream().mapToDouble(split -> split.getAmount()).sum();
        return (total - amount) < 0.1;
    }

    @Override
    public void calculateAmounts(List<Split> splits, double total) {
        //already set by user
    }
    
}
