public class StudentFineStrategy implements IFineStrategy {

    @Override
    public double calculateFine(long days) {
        return days > 14 ? (days - 14) * 1.0 : 0;
    }
    
}
