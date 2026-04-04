package LogsHandler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class LogReader {
    private final String filename;

    public LogReader(String filename) {
        this.filename = filename;
    }

    public List<String> ReadFile() {
        Path path = Paths.get(filename);
        try {
            List<String> lines = Files.readAllLines(path);
            return lines;
        } catch(IOException err) {
            System.out.println("Something went wrong");
            err.printStackTrace();
        }
        return null;
    }
}
