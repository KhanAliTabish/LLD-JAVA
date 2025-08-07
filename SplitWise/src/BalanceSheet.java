
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class BalanceSheet {
    private static BalanceSheet instance;
    
    private final Map<String, Map<String, Double>> balances = new HashMap<>();

    public static synchronized  BalanceSheet getInstance(){
        if(instance == null)
            instance = new BalanceSheet();
        return instance;
    }

    public void addExpense(Expense expense){
        String payerId = expense.getPaidBy().getName();
        for (Split split : expense.getSplits()) {
            String borrowerId = split.getUser().getName();
            double amount = split.getAmount();
            if (payerId.equals(borrowerId)) continue;
                updateBalance(payerId, borrowerId, amount);
            }
    }

    private void updateBalance(String payerId, String borrower, double amount) {
        balances.putIfAbsent(payerId, new HashMap<>());
        balances.putIfAbsent(borrower, new HashMap<>());
        balances.get(payerId).put(borrower,
        balances.get(payerId).getOrDefault(borrower, 0.0) + amount);
        balances.get(borrower).put(payerId,
        balances.get(borrower).getOrDefault(payerId, 0.0) - amount);
    }

    public void showBalance(){
        Set<String> shown = new HashSet();
        for(String user1: balances.keySet()){
            for(Map.Entry<String, Double> balance: balances.get(user1).entrySet()){
                String user2 = balance.getKey();
                Double amount = balance.getValue();
                String key = user1 + '-' + user2;
                if (shown.contains(key) || shown.contains(user2 + "-" + user1) || amount == 0) continue;
                if (amount > 0) {
                    System.out.println(user2 + " owes " + amount + " to " +user1);
                } else {
                    System.out.println(user1 + " owes " + (-amount) + " to " +user2);
                }
                shown.add(key);

            }
        }
    }
}
