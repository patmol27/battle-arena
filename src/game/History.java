package game;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class History {
    public List showHistory() {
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

        return historyList;
    }

    public void clearHistory(List historyList) {
        historyList.clear();
    }
}
