import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataFileReader {
    private final String filename;

    public DataFileReader(String filename) {
        this.filename = filename;
    }

    public List<String> readLines() throws FileNotFoundException {
        List<String> result = new ArrayList<>();
        File file = new File(filename);
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                result.add(scanner.nextLine());
            }
        }
        return result;
    }
}
