package Lesson13;
import java.nio.file.*;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Старт");
        Path pathOrigin = Path.of(" ");
        Path path = Path.of("Lesson13", "tmp");
        Path file1 = Path.of("notes.txt");
        System.out.println(path.normalize().toAbsolutePath());

        // Files.createFile(file1);
        // Files.copy(path, path2, StandardCopyOption.REPLACE_EXISTING);
        // Files.move(path, path2, StandardCopyOption.REPLACE_EXISTING);
        // Files.delete(path);


        Path file = Path.of("Lesson13", "report.txt");
        System.out.println(file.toString());
        System.out.println(file.toAbsolutePath());
        file = file.toAbsolutePath();
        System.out.println("Файл существует? " + Files.exists(file));
        if (!Files.exists(file)) {
            Files.createFile(file);
        }
        System.out.println("Файл существует? " + Files.exists(file));


        Path directory = Path.of("Lesson13", "tmp");
        System.out.println(directory.toAbsolutePath());
        System.out.println("Это директория?" + Files.isDirectory(directory));
        System.out.println("Она существует?" + Files.exists(directory));

        if (!Files.exists(directory)) {
            Files.createDirectory(directory);
        }

        System.out.println("Это директория?" + Files.isDirectory(directory));
        System.out.println("Она существует?" + Files.exists(directory));

        Path fileInDirectory = directory.resolve("report.txt");
        System.out.println("Файл в директории существует?" + Files.exists(fileInDirectory));
        Files.copy(file, fileInDirectory, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Файл в директории существует?" + Files.exists(fileInDirectory));

        Path dir = Path.of("Lesson13");

        System.out.println("Все:");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path p : stream) {
                System.out.println(p.getFileName());
            }
        }

        System.out.println("Только txt:");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir, "*.txt")) {
            for (Path p : stream) {
                System.out.println(p.getFileName());
            }
        }

        System.out.println("Только log:");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir, "*.log")) {
            for (Path p : stream) {
                System.out.println(p.getFileName());
            }
        }
    }
}
