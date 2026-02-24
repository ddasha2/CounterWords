import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;

public class WordCount{

    public List<Map.Entry<String, Integer>> analyze(String directoryPath) throws IOException {
        Path rootDir = Paths.get(directoryPath);

        if (!Files.exists(rootDir)) {
            throw new IllegalArgumentException("Каталог не существует: " + directoryPath);
        }
        if (!Files.isDirectory(rootDir)) {
            throw new IllegalArgumentException("Указанный путь не является каталогом: " + directoryPath);
        }

        Map<String, Integer> wordCount = new HashMap<>();
        List<Path> txtFiles = new ArrayList<>(); // для подсчёта найденных файлов

        try (Stream<Path> walk = Files.walk(rootDir)) {
            walk.filter(Files::isRegularFile)
                    .filter(path -> path.toString().toLowerCase().endsWith(".txt"))
                    .forEach(file -> {
                        txtFiles.add(file);
                        processFile(file, wordCount);
                    });
        }

        List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(wordCount.entrySet());
        sortedEntries.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
        return sortedEntries;
    }

    private void processFile(Path file, Map<String, Integer> wordCount) {
        try {
            String content = Files.readString(file, StandardCharsets.UTF_8);
            String[] words = content.toLowerCase().split("(?U)\\W+");
            for (String word : words) {
                if (!word.isEmpty()) {
                    wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                }
            }
        } catch (IOException e) {
            System.err.println("Не удалось прочитать файл: " + file + " - " + e.getMessage());
        }
    }
}