public class ProcessTransactionState implements  IATMState {
    private TransactionTypes type;
    private double amount = 0;
   
    @Override
    public void insertCard(ATMContext context, Card card) {
        System.out.println("Card already inserted.");
    }

    @Override
    public void enterPin(ATMContext context, String pin) {
        System.out.println("Pin already verified.");
    }

    @Override
    public void selectTransaction(ATMContext context) {
        Card card = context.getCurrentCard();
        ITransactionProcessor tx = TransactionFactory.getTransaction(type, amount, card);
        tx.process();
        setAmount(0);
    }

    @Override
    public void exit(ATMContext context) {
        System.out.println("Card returned. Thank you!");
        context.setCurrentState(new ReadyState());
    }
    
    public void setType(TransactionTypes value) {
      this.type = value;
    }

    public void setAmount(double value) {
      this.amount = value;
    }


}
