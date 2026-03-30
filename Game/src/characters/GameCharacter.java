package characters;

import interfaces.Actionable;
import interfaces.Consumable;

abstract public class GameCharacter implements Actionable {
    String name;
    int health;
    int baseAttackPower;
    private boolean isDefending;

    public String getName() {
        return this.name;
    }
    /**
     * heal take the amount and increase the health
     *
     * @param amount
     */
    public void heal(int amount) {
        health += amount;
        System.out.println(name + " healed by " + amount + ". Health is now" + health);
    }
    /**
     * Character base attack power
     *
     * @return attack power of the game character
     */
    public int getBaseAttackPower() {
        return this.baseAttackPower;
    }
    /**
     * set the base attack power
     *
     * @param power of the character
     */
    public void setBaseAttackPower(int power) {
        this.baseAttackPower += power;
    }
    /**
     * Add the health of the game character
     *
     * @return this.health
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * defending enemy
     */
    public void defend() {
        this.isDefending = true;
        System.out.println(this.name + " is defending ");
    }
    /**
     * return the status of the game character defend mode
     *
     * @return this.isdefending
     */
    public boolean isDefend() {
        return this.isDefending;
    }

    /**
     * set the isdefending status
     *
     * @param isdefend
     */
    public void setIsDefending(boolean isdefend) {
        this.isDefending = isdefend;
    }

    /**
     * by using useItem we can use the consumable boosters
     *
     * @param item
     */
    public void useItem(Consumable item) {
        item.consume(this);
    }
}
