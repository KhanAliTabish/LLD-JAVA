public class CardBlockState implements IATMState {
     @Override
    public void insertCard(ATMContext context, Card card) {
        System.out.println("Card is blocked. Exiting");
         exit(context);
    }

    @Override
    public void enterPin(ATMContext context, String pin) {
        System.out.println("Card is blocked. Exiting");
         exit(context);
    }

    @Override
    public void selectTransaction(ATMContext context) {
        System.out.println("Card is blocked. Exiting");
        exit(context);
    }

    @Override
    public void exit(ATMContext context) {
        System.out.println("Exiting and returning card");
        context.setCurrentState(new ReadyState());
    }
}
