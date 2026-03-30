package boosters;

import characters.GameCharacter;
import interfaces.Consumable;

public class PowerElixir implements Consumable {
    /**
     * power Exilir consume add the attack power
     * @param character
     */
    @Override
    public void consume(GameCharacter character) {
        character.setBaseAttackPower(10);
        System.out.println(character.getName() + "'s power increased to" + character.getBaseAttackPower());

    }
}
