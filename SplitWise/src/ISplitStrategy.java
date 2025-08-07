import java.util.List;

public interface ISplitStrategy {
    boolean validate(List<Split> splits, double total);
    void calculateAmounts(List<Split> splits, double total);
}
