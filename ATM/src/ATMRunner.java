public class ATMRunner {
    public static void main(String[] args) throws Exception {
        Account account = new Account();
        account.getBalance();

        Card card = new Card("1234");
        card.setAccount(account);

        ATMUser user = new ATMUser("Ali");
        user.setCard(card);

        ATMContext context = new ATMContext();
        context.setCurrentUser(user);

        context.insertCard(card);
        context.enterPin("1234");
        context.selectTransaction(TransactionTypes.SHOW_BALANCE,0);
        context.exit(context);

        context.insertCard(card);
        context.enterPin("1234");
        context.selectTransaction(TransactionTypes.DEPOSIT,1000);
        context.exit(context);

        System.out.println(" "+ card.getAccount().getBalance());

        context.insertCard(card);
        context.enterPin("1234");
        context.selectTransaction(TransactionTypes.WITHDRAW,500);
        context.exit(context);


        context.insertCard(card);
        context.enterPin("1111");
        context.enterPin("1111");
        context.enterPin("1111");
        context.enterPin("1111");

    }
}
