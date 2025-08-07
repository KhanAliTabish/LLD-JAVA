
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import jdk.jfr.Percentage;

public class SplitwiseApp {
    public static void main(String[] args) throws Exception {
        BalanceSheet balanceSheet = BalanceSheet.getInstance();
        Person u1 = new Person("Ali", "email", UUID.randomUUID().toString());
        Person u2 = new Person("Yasir", "email", UUID.randomUUID().toString());
        Person u3 = new Person("Hayat", "email", UUID.randomUUID().toString());

        Group group = new Group("BBQ", Arrays.asList(u1,u2,u3));

        //equal split
        List<Split> equalSplits = Arrays.asList(
            new EqualSplit(u1),new EqualSplit(u2),new EqualSplit(u3)
        );

        Expense expense1 = new Expense(u1, 90, ExpenseType.EQUAL, equalSplits);
        System.out.println("======================EQUAL SPLIT FOR 90=============================");
        group.addExpense(expense1);
        balanceSheet.showBalance();
        System.out.println("===================================================");
        System.out.println();System.out.println();System.out.println();

        //exact split
        List<Split> exactSplits = List.of(
            new ExactSplit(u1),
            new ExactSplit(u2),
            new ExactSplit(u3)
        );
        exactSplits.get(0).setAmount(100);
        exactSplits.get(1).setAmount(200);
        exactSplits.get(2).setAmount(100);

        Expense expense2 = new Expense(u1,400, ExpenseType.EXACT, exactSplits);
        System.out.println("======================EXACT SPLIT FOR 90=============================");
        group.addExpense(expense2);
        balanceSheet.showBalance();
        System.out.println("===================================================");
        System.out.println();System.out.println();System.out.println();

        //percentage split
        List<Split> percentSplits = List.of(
            new PercentageSplit(u1, 50),
            new PercentageSplit(u2, 30),
            new PercentageSplit(u3, 20)
        );
       Expense expense3 = new Expense(u3,100, ExpenseType.PERCENTAGE, percentSplits);
        System.out.println("======================PERCENTAGE SPLIT FOR 90=============================");
        group.addExpense(expense3);
        balanceSheet.showBalance();
        System.out.println("===================================================");
        System.out.println();System.out.println();System.out.println();

    }
}
