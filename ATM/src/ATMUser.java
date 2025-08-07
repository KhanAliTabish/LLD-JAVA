
import java.util.UUID;

public class ATMUser {
    private String id;
    private String name;
    private Card card;

    public ATMUser(String name){
        id = UUID.randomUUID().toString();
        this.name = name;
    }

    public String getId() {
      return this.id;
    }
    public void setId(String value) {
      this.id = value;
    }

    public String getName() {
      return this.name;
    }
    public void setName(String value) {
      this.name = value;
    }

    public Card getCard() {
      return this.card;
    }
    public void setCard(Card value) {
      this.card = value;
    }
}
