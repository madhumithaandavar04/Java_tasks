import java.util.Scanner;

interface Actionable {
    abstract void attack();

    abstract void defend();
}

interface Consumable {
    void consume(GameCharacter character);
}

abstract class GameCharacter implements Actionable {
    String name;
    int health;
    int baseAttackPower;

    /**
     * takedamage get amount and remove the amount from health
     * 
     * @param amount
     */
    public void takeDamage(int amount) {
        health -= amount;
        System.out.println("Took damager successfully: Your current health is" + health);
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

    // abstract void useItem(Consumable item);
     void useItem(Consumable item) {
        item.consume(this);

    }
}

class Mage extends GameCharacter {
    public Mage(String name) {
        this.name = name;
        this.health = 80;
        this.baseAttackPower = 25;
    }

    /**
     * attacking the opponent
     */
    public void attack() {
        System.out.println(name + "attack using fireball damage:" + baseAttackPower);
        
    }

    /**
     * defend the opponent
     */
    public void defend() {
        System.out.println(name + "in defend method");

    }

    // void useItem(Consumable item) {
    //     item.consume(this);

    // }

}

class Warrior extends GameCharacter {
    public Warrior(String name) {
        this.name = name;
        this.health = 100;
        this.baseAttackPower = 10;

    }

    /**
     * attacking the opponent
     */
    public void attack() {
        System.out.println(this.name + "attack using ... base attack power" + baseAttackPower);
    }

    /**
     * defend the opponent
     */
    public void defend() {
        System.out.println(this.name + "warrior defend method");
    }

    // @Override
    // public void useItem(Consumable item) {
    //     item.consume(this);

    // }

}

class PowerElixir implements Consumable {
    /**
     * consume add the attack power
     * 
     * @param character
     * 
     */
    public void consume(GameCharacter character) {
        character.baseAttackPower += 10;
        System.out.println(character.name + "'s power increased");
    }

}

class HealthPotion implements Consumable {
    /**
     * healthpotion add the health
     * 
     * @param character
     */
    @Override
    public void consume(GameCharacter character) {
        character.heal(20);

    }
}

public class Game {
    public static void main(String[] args) {

        // 1. create characters
        Mage madhu = new Mage("madhu the mage");
        Warrior enemy = new Warrior("subha the warrior");

        // 2.create item
        PowerElixir powerup = new PowerElixir();
        HealthPotion gainhealth = new HealthPotion();

        System.out.print("----battle start----");
        System.out.println("Enter the option: (1 or 0) " + "\n" + "1.Start the game" + "\n" + "0.End the game");
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();

        while (choice == 1) {
            System.out.println("Madhu turn:");
            System.out.println("Choose action(1 or 2 or 3 or 4 ):\n1.attack\n 2.defend\n 3.powerup\n 4.gain health\n");
            int action = sc.nextInt();
            if (action == 1) {
                madhu.attack();
            } else if (action == 2) {
                madhu.defend();
            } else if (action == 3) {
                powerup.consume(madhu);

            } else if (action == 4) {
                gainhealth.consume(madhu);
            }
            System.out.println("Enemy turn:");
            System.out.println("Choose action(1 or 2 or 3 or 4 ):\n1.attack\n 2.defend\n 3.powerup\n 4.gain health\n");
            int action1 = sc.nextInt();
            if (action1 == 1) {
                enemy.attack();
            } else if (action1 == 2) {
                enemy.defend();
            } else if (action1 == 3) {
                powerup.consume(enemy);

            } else if (action1 == 4) {
                gainhealth.consume(enemy);
            }
        }

    }
}