import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Arrays;
import java.util.List;

public class ReaderWriterWork {

    public static void main(String[] args) throws IOException {
        Path path = Path.of("text.txt");
        Path pathTo = Path.of("text_copy.txt");

        /* Чтение */
        System.out.println("\n \t");

        System.out.println("\nСпособ 1!");
        String text = Files.readString(path, StandardCharsets.UTF_8);
        text.length();
        text.isBlank(); // == "    \t"
        text.isEmpty(); // == ""
        System.out.println(text);

        System.out.println("\nСпособ 2!");
        List<String> text2 = Files.readAllLines(path, StandardCharsets.UTF_8);
        for (String string : text2) {
            System.out.println(string);
        }

        System.out.println("\nСпособ 3!");
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String string;
            while ((string = br.readLine()) != null){
                System.out.println(string);
            }
        }
        /* Запись */
        System.out.println("\nСпособ 1!");
        Files.writeString(pathTo, text);
        
        System.out.println("\nСпособ 2!");
        // Files.write(pathTo, text2, StandardCharsets.UTF_8, StandardOpenOption.APPEND);
        Files.write(pathTo, text2, StandardCharsets.UTF_8);

        System.out.println("\nСпособ 3!");
        try (BufferedWriter bw = Files.newBufferedWriter(pathTo)) {
            for (int i = 0; i < text2.size(); i++) {
                bw.write(text2.get(i).length() + " " + text2.get(i));
                bw.newLine();
                // или bw.write("\n");
            }
        }
        /* Бинарь */
        Path pathBin = Path.of("image.png");
        Path pathBinNew = Path.of("image_copy.png");
        try (
            InputStream in = Files.newInputStream(pathBin);
            OutputStream out = Files.newOutputStream(pathBinNew)) {
                byte[] bytes = new byte[6];
                int count;
                while ((count = in.read(bytes)) != -1) {
                    // System.out.println(Arrays.toString(bytes));
                    out.write(bytes, 0, count);
                }
            }


    }
}