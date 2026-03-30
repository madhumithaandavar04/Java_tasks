import boosters.HealthPotion;
import boosters.PowerElixir;
import characters.GameCharacter;

import java.util.Scanner;

public class GetInput {
    public static void  play(GameCharacter player1, GameCharacter player2){
        PowerElixir powerUp = new PowerElixir();
        HealthPotion gainHealth = new HealthPotion();
        System.out.println(player1.getName() + " turn:");
        System.out.println("Choose action(1 or 2 or 3 or 4 ):\n 1.attack\n 2.defend\n 3.powerup\n 4.gain health\n");
        Scanner sc=new Scanner(System.in);
        int action1 = sc.nextInt();
        if (action1 == 1) {
            player1.attack(player2,player1.getBaseAttackPower());
        } else if (action1 == 2) {
            player1.defend();
        } else if (action1 == 3) {
            player1.useItem(powerUp);

        } else if (action1 == 4) {
            player1.useItem(gainHealth);
        }
    }
}
