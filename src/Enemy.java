// Enemy combatant. Stats are copied from an affinity template,
// with randomisation applied beforehand by enemyBuilder.
public class Enemy extends Character {

    public Enemy(String name, Character affinityType) {
        super(affinityType.getAffinity(), affinityType.getAttackPower(), affinityType.getMagicPower(),
                affinityType.getHealth(), affinityType.getDefense(), affinityType.getElusion());
        setName(name);
        setType("Enemy");
    }

    // Prints affinity type and enemy name to System.out (debugging helper)
    public void printEnemy() {
        System.out.println(getAffinity().name() + " " + getName());
    }
}
