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
        if (player.getHp() == 0) {
            winner = computer.getName() + " has won with " + computer.getHp() + " HP remaining.";
            System.out.println("Game is over! " + winner);
            System.out.println("");

        } else if (computer.getHp() == 0) {
            winner = player.getName() + " has won with " + player.getHp() + " HP remaining.";
            System.out.println("Game is over! " + winner);
            System.out.println("");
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
            while (true) {
                System.out.println("--------------------");
                System.out.println(playerCharacter.getName() + "'s turn!");
                System.out.println("--------------------\n");

                act("1", playerCharacter, computerCharacter, false);

                if (playerCharacter.getCooldown() > 0) {
                    blockSpecialAbility(playerCharacter, computerCharacter);
                } else {
                    while (true) {
                        System.out.println("Choose an action. You can pick between:\n1. Attack\n2. Special ability\n" +
                                "----------\n3. Character information");
                        String chosenPlayerAction = scanner.nextLine();
                        System.out.println("");

                        if (chosenPlayerAction.trim().equals("1") || chosenPlayerAction.trim().equals("2")) {
                            act(chosenPlayerAction, playerCharacter, computerCharacter, true);
                            break;
                        } else if (chosenPlayerAction.trim().equals("3")) {
                            CharacterStats characterStats = new CharacterStats();
                            characterStats.showStats();
                        } else {
                            System.out.println("You didn't pick a valid action! Try again.");
                        }
                    }
                }

                System.out.println("--------------------");
                System.out.println(computerCharacter.getName() + "'s turn!");
                System.out.println("--------------------\n");

                act("1", computerCharacter, playerCharacter, false);

                if (computerCharacter.getCooldown() > 0) {
                    blockSpecialAbility(computerCharacter, playerCharacter);
                } else {
                    String randomisedComputerAction = String.valueOf(random.nextInt(1, 3));
                    act(randomisedComputerAction, computerCharacter, playerCharacter, true);
                }
            }
        } catch (RuntimeException e) {
            gameOver(playerCharacter, computerCharacter);
            BattleArenaClient.sendResult(winner);
        }
    }

    public void act(String chosenAction, Character attackingCharacter, Character defendingCharacter, boolean secondAttack) {
        String againText = "";
        if (secondAttack) {
            againText = "again ";
        }

        if (chosenAction.equals("1")) {
            int damageByPlayer = attackingCharacter.giveDamage();
            System.out.println(attackingCharacter.getName() + " (" +
                    attackingCharacter.getCharacterType().toString().toLowerCase() +
                    ") attacks " + againText + "and deals " + damageByPlayer + " damage!");

            int computerHp = defendingCharacter.takeDamage(damageByPlayer);
            System.out.println(defendingCharacter.getName() + " (" +
                    defendingCharacter.getCharacterType().toString().toLowerCase() +
                    ") is currently at " + computerHp + " HP.\n");
            defendingCharacter.setHp(computerHp);

        } else if (chosenAction.equals("2")) {
            int specialAbilityResult = attackingCharacter.specialAbility();
            if (attackingCharacter.getCharacterType().equals(CharacterType.WARRIOR)) {
                System.out.println(attackingCharacter.getName() + " (" +
                        attackingCharacter.getCharacterType().toString().toLowerCase() +
                        ") uses shield!\n");

            } else if (attackingCharacter.getCharacterType().equals(CharacterType.MAGE)) {
                int playerHealingAmount = specialAbilityResult;
                System.out.println(attackingCharacter.getName() + " (" +
                        attackingCharacter.getCharacterType().toString().toLowerCase() +
                        ") heals for " + playerHealingAmount + " HP!");
                System.out.println(attackingCharacter.getName() + " (" +
                        attackingCharacter.getCharacterType().toString().toLowerCase() +
                        ") is currently at " + attackingCharacter.getHp() + " HP.\n");

            } else if (attackingCharacter.getCharacterType().equals(CharacterType.ROGUE)) {
                int specialAbilityDamage = specialAbilityResult;
                System.out.println(attackingCharacter.getName() + " (" +
                        attackingCharacter.getCharacterType().toString().toLowerCase() +
                        ") deals " + specialAbilityDamage + " damage.");

                int computerHp = defendingCharacter.takeDamage(specialAbilityDamage);
                System.out.println(defendingCharacter.getName() + " (" +
                        defendingCharacter.getCharacterType().toString().toLowerCase() +
                        ") is currently at " + computerHp + " HP.\n");
                defendingCharacter.setHp(computerHp);
            }

            attackingCharacter.setCooldown(2);
        }

        if (defendingCharacter.getHp() == 0) {
            throw new RuntimeException();
        }

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void blockSpecialAbility(Character attackingCharacter, Character defendingCharacter) {
        int attackerCooldown = attackingCharacter.getCooldown();

        String pluralS = "s";
        if (attackerCooldown == 1) {
            pluralS = "";
        }
        System.out.println("Special ability is currently on a cooldown and can't be used\nthis turn (" +
                attackerCooldown + " turn" + pluralS + " left until special ability can be used), so ");

        act("1", attackingCharacter, defendingCharacter, true);

        attackerCooldown--;
        attackingCharacter.setCooldown(attackerCooldown);

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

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

        System.out.println("");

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
