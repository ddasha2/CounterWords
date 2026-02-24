import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Использование: java Main <путь_к_каталогу>");
            System.out.println("Пример: java Main C:\\Documents\\texts");
            return;
        }

        String directoryPath = args[0];

        WordCount analyzer = new WordCount();

        try {
            List<Map.Entry<String, Integer>> results = analyzer.analyze(directoryPath);

            if (results.isEmpty()) {
                System.out.println("Не найдено слов для анализа (возможно, нет .txt файлов или они пусты).");
                return;
            }

            System.out.println("Слова в порядке убывания частоты:");
            for (Map.Entry<String, Integer> entry : results) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }

        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка в пути: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Произошла ошибка при анализе: " + e.getMessage());
        }
    }
}