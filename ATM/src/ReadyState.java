public class ReadyState implements IATMState {

    @Override
    public void insertCard(ATMContext context, Card card) {
        System.out.println("Card inserted");
        context.setCurrentState(new EnterPinState());
    }

    @Override
    public void enterPin(ATMContext context, String pin) {
        System.out.println("Please insert a card");
    }

    @Override
    public void selectTransaction(ATMContext context) {
        System.out.println("Please insert a card");
    }

    @Override
    public void exit(ATMContext context) {
         System.out.println("Please insert a card");
    }
    
}
