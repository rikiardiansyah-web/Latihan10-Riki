import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class DataFileWriter {
    private final String filename;

    public DataFileWriter(String filename) {
        this.filename = filename;
    }

    public void writeLines(List<String> lines) throws IOException {
        try (FileWriter fw = new FileWriter(filename);
             PrintWriter pw = new PrintWriter(fw)) {
            for (String line : lines) {
                pw.println(line);
            }
        }
    }
}
