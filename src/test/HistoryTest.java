package test;

import game.History;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HistoryTest {

    @Test
    void showHistoryShouldShowMatchHistory() {
        History history = new History();
        List<String> realHistoryList = history.showHistory();

        List<String> expectedHistoryList = new ArrayList<>();

        File textFile = new File("GameResult.txt");

        try (Scanner scanner = new Scanner(textFile)) {
            while (scanner.hasNextLine()) {
                expectedHistoryList.add(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        assertEquals(expectedHistoryList, realHistoryList);
    }
}
