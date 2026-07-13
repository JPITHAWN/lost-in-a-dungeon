// Design Pattern: Strategy — basic attack (90% hit, +10 damage)
public class AttackBasic implements AttackStrategy {
    @Override
    public double getAttackDamage() {
        return 10.0;
    }

    @Override
    public int getAccuracy() {
        return 90;
    }

    @Override
    public String printAttack(Character character) {

        return (character.getType() + " used a basic attack!\n");
    }
}
