// Design Pattern: Strategy — heavy attack (70% hit, +15 damage)
public class AttackHeavy implements AttackStrategy {
    @Override
    public double getAttackDamage() {
        return 15.0;
    }

    @Override
    public int getAccuracy() {
        return 70;
    }

    @Override
    public String printAttack(Character character) {

        return (character.getType() + " used a heavy attack!\n");
    }
}
