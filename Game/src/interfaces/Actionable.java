package interfaces;

import characters.GameCharacter;

/**
 * attack action damage the opponent health
 */
public interface Actionable{
   void attack(GameCharacter character, int damage);
    abstract void defend();
}
