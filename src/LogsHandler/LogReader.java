package LogsHandler;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class LogReader {
    private final String filename;

    public LogReader(String filename) {
        this.filename = filename;
        ReadFile();
    }

    public void ReadFile() {
        Path path = Paths.get(filename);
        try {
            List<String> lines = Files.readAllLines(path);

            // pick every line split it according to spaces etc
            lines.forEach(line -> {
                String[] splitLine = line.split("\\s+");
                Arrays.stream(splitLine).forEach(System.out::println);
            });
        } catch(IOException err) {
            System.out.println("Something went wrong");
            err.printStackTrace();
        }
    }
}
