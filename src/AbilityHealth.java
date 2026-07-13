// Design Pattern: Strategy — health-restore ability (+20 health, costs 5 mana)
public class AbilityHealth implements AbilityStrategy {
    @Override
    public double getAttackIn() {
        return 0.0;
    }

    @Override
    public double getHealthIn() {
        return 20.0;
    }

    @Override
    public double getManaCost() {
        return 5.0;
    }

    @Override
    public double getElusionIn() {
        return 0.0;
    }

    @Override
    public String printAbility(Character character) {
        return (character.getType() + " used Inversion of Vigor.\n");
    }
}
