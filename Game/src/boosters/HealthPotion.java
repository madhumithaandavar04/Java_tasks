package boosters;

import characters.GameCharacter;
import interfaces.Consumable;

public class HealthPotion implements Consumable {
    /**
     * health potion add the health
     * @param character
     */
    @Override
    public void consume(GameCharacter character) {
        character.heal(20);

    }
}
