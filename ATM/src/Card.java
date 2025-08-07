
import java.util.UUID;

public class Card {
    private String id;
    private String pin;
    private CardState state;
    private Account account;

    public Card(String pin){
        id = UUID.randomUUID().toString();
        this.pin = pin;
        state = CardState.ACTIVE;
    }

    public boolean validatePin(String pin){
        boolean matched = this.pin.equals(pin);
        if(matched){
            System.out.println("Pin matched");
        }else{
            System.out.println("Pin not matched");
        }
        return matched;
    }

    public String getId() {
      return this.id;
    }
    public void setId(String value) {
      this.id = value;
    }

    public String getPin() {
      return this.pin;
    }
    public void setPin(String value) {
      this.pin = value;
    }

    public Account getAccount() {
      return this.account;
    }
    public void setAccount(Account value) {
      this.account = value;
    }

    public CardState getState() {
      return this.state;
    }
    public void setState(CardState value) {
      this.state = value;
    }
}
