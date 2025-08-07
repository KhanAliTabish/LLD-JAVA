public class FacultyFineStrategy implements IFineStrategy {

    @Override
    public double calculateFine(long days) {
        return days > 30 ? (days - 30) * 1.0 : 0;
    }
    
}