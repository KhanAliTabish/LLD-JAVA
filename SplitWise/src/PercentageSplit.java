public class PercentageSplit extends Split{
    private double percent;
    public PercentageSplit(Person user, double percent){
        super(user);
        this.percent = percent;
    }

    public double getPercent() {
      return this.percent;
    }
    public void setPercent(double value) {
      this.percent = value;
    }
}