
import java.util.UUID;

public class Gate {
    private final String gateId;
    public Gate() { this.gateId = UUID.randomUUID().toString(); }
    public String getGateId() { return gateId; }
}
