package game;

public class Warrior extends Character {

    private static final int MAXIMUM_HP = 120;

    private static final int MINIMUM_DAMAGE = 9;
    private static final int MAXIMUM_DAMAGE = 19;
    private boolean shield = false;
    private boolean canUseShield = true;

    public Warrior(String name) {
        super(MAXIMUM_HP, name, MINIMUM_DAMAGE, MAXIMUM_DAMAGE, 0);
    }

    public void useShield () {
        if (canUseShield == true) {
            shield = true;
            canUseShield = false;
        }
    }

    @Override
    public int takeDamage (int damage) {
        if (shield == true) {
            shield = false;
            System.out.println("The attack gets absorbed by the shield! No damage taken and shield destroyed!");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        } else {
            super.takeDamage(damage);
            canUseShield = true;
        }

        return getHp();
    }

    public int specialAbility() {
        useShield();
        //takeDamage();
        return 0;
    }

    @Override
    public AlternateCharacter getCharacterType() {
        return AlternateCharacter.WARRIOR;
    }
}