public class TransactionFactory {
    public static ITransactionProcessor getTransaction(TransactionTypes type, double amount, Card card){
        switch (type) {
          
                 case TransactionTypes.DEPOSIT -> {
                     return new DepositTransaction(card, amount);
            }
             
                 case TransactionTypes.WITHDRAW -> {
                     return new WithdrawTransaction(card,amount);
            }
                 case TransactionTypes.SHOW_BALANCE -> {
                     return new ShowBalanceTransaction(card);
            }
            default -> throw new AssertionError("Type not Supported");
        }
    }
}
