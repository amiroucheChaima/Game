package combat;

import units.Unit;
import java.util.Random;

public class CombatManager {
    private static final Random random = new Random();

    public static void fight(Unit attacker, Unit defender) {
        // Ajout d'un facteur aléatoire (0 à 5)
        int luck = random.nextInt(6);
        int damage = attacker.getAttack() + luck;
        
        defender.receiveDamage(damage);
        
        System.out.println(attacker.getName() + " attaque " + defender.getName() + 
                           " et inflige " + damage + " dégâts.");
    }
}
