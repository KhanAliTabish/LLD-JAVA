public class DepositTransaction implements ITransactionProcessor {
    private Card card;
    private double amount;
    public DepositTransaction(Card card, double amount) {
        this.card = card;
        this.amount = amount;
    }

    @Override
    public void process() {
       card.getAccount().deposit(amount);
    }
    
}
