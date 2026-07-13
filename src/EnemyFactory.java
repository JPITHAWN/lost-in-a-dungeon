import java.util.Random;

// Generates random Enemy instances with randomised stats and names.
public class EnemyFactory {
    private static final String[] enemiesList = {"Goblin", "Ogre", "Zombie", "Demon", "Vampire", "Giant"};
    private static final Random rand = new Random();

    // Picks a random affinity template, randomises its stats, and wraps it in an Enemy
    public static Enemy generateEnemy() {
        Character enemy = generateAffinity();
        enemy.setAttackPower(rStat(enemy.getAttackPower()));
        enemy.setMagicPower(rStat(enemy.getMagicPower()));
        enemy.setHealth(rStat(enemy.getHealth()));
        enemy.setDefense(rStat(enemy.getDefense()));
        enemy.setElusion(rStat(enemy.getElusion()));
        return new Enemy(enemiesList[rand.nextInt(enemiesList.length)], enemy);
    }

    public static Character generateAffinity() {
        // Only picks from affinities 1-5 (SHADOWLING excluded by using nextInt(5))
        return AffinityFactory.setAffinity(Integer.toString(rand.nextInt(5) + 1));
    }

    // Adds a random value in [-5, +5] to a base stat
    private static double rStat(double stat) {
        return stat + rand.nextInt(11) - 5;
    }
}
