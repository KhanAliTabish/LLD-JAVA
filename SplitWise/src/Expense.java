
import java.util.List;
import java.util.UUID;

public class Expense {
    private final String id;
    private final Person paidBy;
    private final double amount;
    private final ExpenseType type;
    private final List<Split> splits;

    public Expense(Person paidBy, double amount, ExpenseType type, List<Split> splits){
        this.paidBy = paidBy;
        this.amount = amount;
        this.type = type;
        this.splits = splits;
        this.id = UUID.randomUUID().toString();
    }

    public String getId() {
      return this.id;
    }
   

    public Person getPaidBy() {
      return this.paidBy;
    }
    
    public double getAmount() {
      return this.amount;
    }
   

    public ExpenseType getType() {
      return this.type;
    }
   

    public List<Split> getSplits() {
      return this.splits;
    }
   
}
