// Design Pattern: Strategy — Harden (+20 defense, costs 5 mana, no dodge chance)
public class DefendHarden implements DefendStrategy {
    @Override
    public double getDefenseIncrease() {
        return 20.0;
    }

    @Override
    public int getEvadeChance() {
        return 0;
    }

    @Override
    public double getManaCost() {
        return 5.0;
    }

    @Override
    public String printDefend(Character character) {

        return (character.getType() + " used Harden.\n");
    }
}
