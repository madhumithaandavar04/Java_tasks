import boosters.HealthPotion;
import boosters.PowerElixir;
import characters.GameCharacter;
import characters.Mage;
import characters.Warrior;

import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        // 1. create characters
        Mage mage;
        Warrior warrior;
        // 2.create item
        System.out.println("----battle start----");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter mage name");
        String name = sc.nextLine();
        mage = new Mage(name);
        System.out.println("Enter warrior name");
        String warriorName = sc.nextLine();
        warrior = new Warrior(warriorName);
        GameCharacter player=mage;
        while (warrior.getHealth() > 0 && mage.getHealth() > 0) {
            mage.setIsDefending(false);
            warrior.setIsDefending(false);
                if (warrior.getHealth() < 0) {
                    return;
                }
               if(player==mage){
                   GetInput.play(mage,warrior);
                   player=warrior;
               }
               else{
                   GetInput.play(warrior,mage);
                   player=mage;
               }
        }
        if (mage.getHealth() > warrior.getHealth()) {
            System.out.println(mage.getName() + " wins");

        } else if (mage.getHealth() < warrior.getHealth()) {
            System.out.println(warrior.getName() + " wins");

        } else {
            System.out.println("Match draw");
        }

    }
}