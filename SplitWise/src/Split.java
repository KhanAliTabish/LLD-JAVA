public abstract class Split {
    private final Person user;
    private double amount;

    public Split(Person user){
        this.user = user;
    }

    public Person getUser() {
      return this.user;
    }

    public double getAmount() {
      return this.amount;
    }
    public void setAmount(double value) {
      this.amount = value;
    }
}
