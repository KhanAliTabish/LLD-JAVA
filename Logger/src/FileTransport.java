import java.io.FileWriter;
import java.io.IOException;

public class FileTransport implements ILogTransport {

    private final String filePath;
    public FileTransport(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void output(String message) {
       try (FileWriter writer = new FileWriter(filePath, true)) {
            writer.write(message + System.lineSeparator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}