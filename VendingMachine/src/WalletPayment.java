public class WalletPayment implements IPaymentStrategy {
    private  double balance;

    public WalletPayment(double balance){
        this.balance = balance;
    }

    public double getBalance() {
      return this.balance;
    }
    public void addBalance(double value) {
      this.balance += value;
    }

    @Override
    public boolean pay(double amount) {
        if(balance >= amount){
            System.out.println("Paying via wallet amount -> Rs."+ amount);
            balance -= amount;
            return true;
        }else{
            System.out.println("Insufficient Balance -> Rs."+ this.balance);
            return false;
        }

    }
}
