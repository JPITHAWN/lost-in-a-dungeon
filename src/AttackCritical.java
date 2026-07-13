// Design Pattern: Strategy — critical attack (25% hit, +30 damage)
public class AttackCritical implements AttackStrategy {
    @Override
    public double getAttackDamage() {
        return 30.0;
    }

    @Override
    public int getAccuracy() {
        return 25;
    }

    @Override
    public String printAttack(Character character) {

        return (character.getType() + " used a critical attack!\n");
    }
}
