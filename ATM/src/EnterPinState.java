public class EnterPinState implements IATMState{

    private static final int MAX_ATTEMPTS = 3;
    private int attempts = 0;

    @Override
    public void insertCard(ATMContext context, Card card) {
         System.out.println("Card is already inserted");
    }

    @Override
    public void enterPin(ATMContext context, String pin) {
       Card card = context.getCurrentCard();
       if(card.validatePin(pin)){
        System.out.println("Pin verified. Please select the transaction Type");
        context.setCurrentState(new ProcessTransactionState());
       }else{
            attempts++;
            if(attempts >= MAX_ATTEMPTS){
                System.out.println("Card blocked due to too many incorrect attempts.");
                card.setState(CardState.BLOCKED);
                context.setCurrentState(new CardBlockState());
            }
       }
    }

    @Override
    public void selectTransaction(ATMContext context) {
        System.out.println("Enter PIN first.");
    }

    @Override
    public void exit(ATMContext context) {
        System.out.println("Exiting. Card returned.");
        context.setCurrentState(new ReadyState());
    }
    
}
