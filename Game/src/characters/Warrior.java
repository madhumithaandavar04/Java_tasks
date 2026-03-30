package characters;

public class Warrior extends GameCharacter {
    public Warrior(String name) {
        this.name = name;
        this.health = 100;
        this.baseAttackPower = 25;
    }

    /**
     * attack reduce the opponent health
     *
     * @param character
     * @param damage
     */

    public void attack(GameCharacter character, int damage) {
        int finalDamage = character.isDefend() ? damage / 2 : damage;
        character.health -= finalDamage;
        System.out.println(this.getName() + " attack " + character.getName() + " for damage:" + finalDamage);
    }


}
