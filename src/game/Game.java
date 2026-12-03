package game;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.*;

public class Game {
    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();
    private String winner;


    public String getWinner() {
        return winner;
    }

    public void gameOver(Character player, Character computer) {
        Character winnerCharacter = null;
        if (player.getHp() == 0){
            winnerCharacter = computer;
        }else if (computer.getHp() == 0){
            winnerCharacter = player;
        }
        if (winnerCharacter != null){
            winner = winnerCharacter.getName() + " has won with " + winnerCharacter.getHp() + " HP remaining.";
            System.out.println("Game is over! " + winner);
            System.out.println();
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
