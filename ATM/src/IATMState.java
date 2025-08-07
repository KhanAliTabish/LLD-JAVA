public interface IATMState {

    public void insertCard(ATMContext context, Card card);
    public void enterPin(ATMContext context,String pin);
    public void selectTransaction(ATMContext context);
    public void exit(ATMContext context);

}
