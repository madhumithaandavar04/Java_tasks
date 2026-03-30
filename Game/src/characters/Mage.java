package characters;

public class Mage extends GameCharacter {
    public Mage(String name) {
        this.name = name;
        this.health = 70;
        this.baseAttackPower = 40;
    }

    /**
     * attacking the opponent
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
