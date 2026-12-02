package game;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Game {
    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();
    private String winner;


    public String getWinner() {
        return winner;
    }

    public void gameOver(Character player, Character computer) {
        if (player.getHp() == 0) {
            winner = "Game is over! " + computer.getName() + " have won with " + computer.getHp() + " remaining";
            System.out.println(winner);

        } else if (computer.getHp() == 0) {
            winner = "Game is over! " + player.getName() + " have won with " + player.getHp() + " remaining";
            System.out.println(winner);
        }
    }

    public void match() {
        CharacterCreation characterCreation = new CharacterCreation();
        Character playerCharacter = characterCreation.setUpPlayerCharacter();
        Character computerCharacter = characterCreation.setUpComputerCharacter();

        System.out.println("Your character: " + playerCharacter.getCharacterType().toString().toLowerCase() +
                "\nThe computer's character: " +
                computerCharacter.getCharacterType().toString().toLowerCase());
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("\nEach character will start each turn by attacking.\n" +
                "Then they will get to choose one additional\naction before their turn ends.\n");
        System.out.println("Let's begin the battle!\n");
        try {
            Thread.sleep(7500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        try {
            MatchTurn matchTurn = new MatchTurn();

            while (true) {
                matchTurn.playerTurn(playerCharacter, computerCharacter, scanner);

                matchTurn.computerTurn(computerCharacter, playerCharacter, random);
            }
        } catch (RuntimeException e) {
            gameOver(playerCharacter, computerCharacter);
            BattleArenaClient.sendResult(winner);
        }
    }
}
