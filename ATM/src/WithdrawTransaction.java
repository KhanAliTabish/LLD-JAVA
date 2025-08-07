public class WithdrawTransaction implements ITransactionProcessor {
    private Card card;
    private double amount;
    public WithdrawTransaction(Card card, double amount) {
        this.card = card;
        this.amount = amount;
    }

    @Override
    public void process() {
       card.getAccount().withdraw(amount);
    }
}
