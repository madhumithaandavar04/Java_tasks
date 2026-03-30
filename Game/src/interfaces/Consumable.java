package interfaces;

import characters.GameCharacter;

/**
 * Consumable get Power elixir or Health potion to boost health and power
 */
public interface Consumable {
     public void consume(GameCharacter character);
}