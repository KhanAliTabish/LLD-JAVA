public class ATMContext  {
    private IATMState currentState;
    private ATMUser currentUser;
    private Card currentCard;

    public ATMContext(){
        this.currentState = new ReadyState();
    }


    public IATMState getCurrentState() {
      return this.currentState;
    }
    public void setCurrentState(IATMState state) {
      this.currentState = state;
    }

    public ATMUser getCurrentUser() {
      return this.currentUser;
    }
    public void setCurrentUser(ATMUser user) {
      this.currentUser = user;
    }

    public Card getCurrentCard() {
      return this.currentCard;
    }
    public void setCurrentCard(Card card) {
      this.currentCard = card;
    }

   
    public void insertCard(Card card) {
       setCurrentCard(card);
       currentState.insertCard(this, card);
    }

   
    public void enterPin( String pin) {
        currentState.enterPin(this, pin);
    }

   
    public void selectTransaction(TransactionTypes type,double  amount) {
      ((ProcessTransactionState) currentState).setType(type);
      ((ProcessTransactionState) currentState).setAmount(amount);
       currentState.selectTransaction(this);
    }

    
    public void exit(ATMContext context) {
        currentState.exit(this);
    }
}
