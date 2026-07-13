// Design Pattern: Strategy — Evade (25% chance to fully dodge next attack, free)
public class DefendEvade implements DefendStrategy {
    @Override
    public double getDefenseIncrease() {
        return 0.0;
    }

    @Override
    public int getEvadeChance() {
        return 25;
    }

    @Override
    public double getManaCost() {
        return 0.0;
    }

    @Override
    public String printDefend(Character character) {

        return (character.getType() + " used Evade.\n");
    }
}
