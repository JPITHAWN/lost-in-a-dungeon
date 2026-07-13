// Design Pattern: Strategy — attack-boost ability (+15 attack, costs 5 mana)
public class AbilityAttack implements AbilityStrategy {
    @Override
    public double getAttackIn() {
        return 15.0;
    }

    @Override
    public double getHealthIn() {
        return 0.0;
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
        return character.getType() + " used the attack increase of the " + character.getAffinity() + " clan.\n";
    }
}
