import java.util.List;

public class PercentageSplitStrategy implements ISplitStrategy {

    @Override
    public boolean validate(List<Split> splits, double total) {
        double sum = 0;
        for (Split split : splits) {
            if (!(split instanceof PercentageSplit)) return false;
            sum += ((PercentageSplit) split).getPercent();
        }
        return Math.abs(sum - 100.0) < 0.01;
    }

    @Override
    public void calculateAmounts(List<Split> splits, double total) {
        for (Split split : splits) {
            double percent = ((PercentageSplit) split).getPercent();
            split.setAmount(total * percent / 100);
        }
    }
    
}