import java.util.List;

public class EqualSplitStrategy implements ISplitStrategy {

    @Override
    public boolean validate(List<Split> splits, double total) {
        return true;
    }

    @Override
    public void calculateAmounts(List<Split> splits, double total) {
        double share = total/ splits.size();
        for(Split split: splits){
            split.setAmount(share);
        }
    }
    
}
