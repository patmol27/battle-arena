package game;

import java.util.Random;

public abstract class Character implements SpecialAbility {

    private int hp;
    private String name;
    private int minimumDamage;
    private int maximumDamage;
    private int cooldown;


    public Character(int hp, String name, int minimumDamage, int maximumDamage, int cooldown) {
        this.hp = hp;
        this.name = name;
        this.minimumDamage = minimumDamage;
        this.maximumDamage = maximumDamage;
        this.cooldown = cooldown;

    }

    private Random random = new Random();

    public int giveDamage(){
        int damage = random.nextInt(minimumDamage, maximumDamage + 1);
        return damage;
    }

    public int takeDamage(int damage){
        hp = hp -(damage);
        if (hp < 0){
            hp = 0;
        }
        return hp;
    }

    public int getHp() {

        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public int getMinimumDamage() {
        return minimumDamage;
    }

    public void setMinimumDamage(int minimumDamage) {
        this.minimumDamage = minimumDamage;
    }

    public int getMaximumDamage() {
        return maximumDamage;
    }

    public void setMaximumDamage(int maximumDamage) {
        this.maximumDamage = maximumDamage;
    }

    public int getCooldown() {
        return cooldown;
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }

    @Override
    public abstract int specialAbility();

    @Override
    public abstract AlternateCharacter getCharacterType();
}
