public class ShowBalanceTransaction implements ITransactionProcessor{
    private Card card;
    public ShowBalanceTransaction(Card card) {
        this.card = card;
       
    }
    @Override
    public void process() {
        card.getAccount().getBalance();
    }
    
}
