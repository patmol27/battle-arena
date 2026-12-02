package game;

import java.util.Random;
import java.util.Scanner;

public class MatchTurn {
    private Action action = new Action();

    public void playerTurn(Character playerCharacter, Character computerCharacter, Scanner scanner) {
        System.out.println("--------------------");
        System.out.println(playerCharacter.getName() + "'s turn!");
        System.out.println("--------------------\n");

        action.act("1", playerCharacter, computerCharacter, false);

        if (playerCharacter.getCooldown() > 0) {
            action.blockSpecialAbility(playerCharacter, computerCharacter);
        } else {
            while (true) {
                System.out.println("Choose an action. You can pick between:\n1. Attack\n2. Special ability\n" +
                        "----------\n3. Character information");
                String chosenPlayerAction = scanner.nextLine();
                System.out.println("");

                if (chosenPlayerAction.trim().equals("1") || chosenPlayerAction.trim().equals("2")) {
                    action.act(chosenPlayerAction, playerCharacter, computerCharacter, true);
                    break;
                } else if (chosenPlayerAction.trim().equals("3")) {
                    CharacterStats characterStats = new CharacterStats();
                    characterStats.showStats();
                } else {
                    System.out.println("You didn't pick a valid action! Try again.");
                }
            }
        }
    }

    public void computerTurn(Character computerCharacter, Character playerCharacter, Random random) {
        System.out.println("--------------------");
        System.out.println(computerCharacter.getName() + "'s turn!");
        System.out.println("--------------------\n");

        action.act("1", computerCharacter, playerCharacter, false);

        if (computerCharacter.getCooldown() > 0) {
            action.blockSpecialAbility(computerCharacter, playerCharacter);
        } else {
            String randomisedComputerAction = String.valueOf(random.nextInt(1, 3));
            action.act(randomisedComputerAction, computerCharacter, playerCharacter, true);
        }
    }
}
