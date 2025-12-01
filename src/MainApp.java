import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        String filename = "data.txt";

        DataFileWriter writer = new DataFileWriter(filename);
        DataFileReader reader = new DataFileReader(filename);

        List<String> sample = Arrays.asList(
            "Ini adalah contoh isi file.",
            "Baris kedua: program menulis lalu membaca file.",
            "Semoga tugas ini membantu :)"
        );

        try {
            writer.writeLines(sample);
            System.out.println("File berhasil ditulis: " + filename);
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan I/O saat menulis file: " + e.getMessage());
            return;
        }

        try {
            List<String> lines = reader.readLines();
            System.out.println("Isi file " + filename + ":");
            for (String l : lines) {
                System.out.println(l);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan: " + e.getMessage());
        }
    }
}
