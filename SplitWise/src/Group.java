
import java.util.List;
import java.util.UUID;

public class Group {
    private List<Person> users;
    private String name;
    private final String id;

    public Group(String name, List<Person> users){
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.users = users;
    }

    public void addUsers(Person user){
        users.add(user);
    }

    public List<Person> getUsers() {
      return this.users;
    }
    public void setUsers(List<Person> value) {
      this.users = value;
    }

    public String getName() {
      return this.name;
    }
    public void setName(String value) {
      this.name = value;
    }

    public void addExpense(Expense expense){
        ISplitStrategy strategy = SplitStrategyFactory.getStrategy(expense.getType());

        if(!strategy.validate(expense.getSplits(), expense.getAmount())){
            throw new IllegalArgumentException("Invalid expense split.");
        }

        strategy.calculateAmounts(expense.getSplits(), expense.getAmount());
        BalanceSheet.getInstance().addExpense(expense);
    }
}
