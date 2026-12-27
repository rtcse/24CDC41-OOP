import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
public class TextFileIO {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("marks.txt");
        try (BufferedWriter w = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            w.write("Anu,85"); w.newLine();
            w.write("Ravi,90"); w.newLine();
        }
        try (BufferedReader r = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = r.readLine()) != null) System.out.println(line);
        }
    }
}
