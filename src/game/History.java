package game;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class History {
    public List<String> showHistory() {
        File textFile = new File("GameResult.txt");

        List<String> historyList = new ArrayList<>();

        try (Scanner scanner = new Scanner(textFile)) {
            while (scanner.hasNextLine()) {
                String historyLine = scanner.nextLine();
                historyList.add(historyLine);
                System.out.println(historyLine);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        System.out.println();

        return historyList;
    }

    public void clearHistory() {
        try {
            Files.newBufferedWriter(Path.of("GameResult.txt"), StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
