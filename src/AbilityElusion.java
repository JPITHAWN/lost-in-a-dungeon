// Design Pattern: Strategy — elusion-boost ability (+10 elusion, costs 10 mana)
public class AbilityElusion implements AbilityStrategy {
    @Override
    public double getAttackIn() {
        return 0.0;
    }

    @Override
    public double getHealthIn() {
        return 0.0;
    }

    @Override
    public double getManaCost() {
        return 10.0;
    }

    @Override
    public double getElusionIn() {
        return 10.0;
    }

    @Override
    public String printAbility(Character character) {
        return character.getType() + " used Coward's Calling.\n";
    }
}
