package game;

public class Action {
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
}
