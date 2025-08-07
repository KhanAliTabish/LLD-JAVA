
import java.util.UUID;

public class Account {
    private String accountNumber;
    private double balance;

    public Account(){
        accountNumber = UUID.randomUUID().toString();
        balance = 0;
    }

    public double getBalance(){
        System.out.println("balance is " + balance);
        return balance;
    }

    public void withdraw(double amount)throws RuntimeException{
        if(amount > balance){
            throw new RuntimeException("Insufficient balance");
        }
        balance-=amount;
        getBalance();
    }

    public void deposit(double amount){
        balance+= amount;
        getBalance();
    }


}
