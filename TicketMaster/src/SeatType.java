import java.util.Random;

public enum SeatType {
    NORMAL,BALCONY,RECLINER;

    private static final Random random = new Random();
    
    public static SeatType getRandomType() {
        SeatType[] values = values();
        return values[random.nextInt(values.length)];
    }
}
