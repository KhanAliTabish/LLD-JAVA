import java.util.Arrays;
import java.util.stream.Collectors;

public class CashPayment implements IPaymentStrategy{
    private double totalInsertedCash = 0;;

    public double getTotalInsertedCash() {
      return this.totalInsertedCash;
    }
    public void insertCash(double amount) {
      if(!Denomination.isValid(amount)){
        throw new IllegalArgumentException("Invalid denomination inserted. Valid denominations are -> "+ Arrays.stream(Denomination.values()).map(d -> String.valueOf(d.getValue())).collect(Collectors.joining(", ")));
      }
      this.totalInsertedCash += amount;
    }

    public void insertCash(Denomination amount) {

      this.totalInsertedCash += amount.getValue();
    }

    @Override
    public boolean pay(double amount){
        if(totalInsertedCash >= amount){
            System.out.println("Paying via cash amount -> Rs."+ amount);
            return true;
        }else{
            System.out.println("Insufficient Balance -> Rs."+ this.totalInsertedCash);
            return false;
        }
    }

    public double getChange(double amount){
        return totalInsertedCash - amount;
    }

    public void reset(){
        this.totalInsertedCash = 0;
    }
}
