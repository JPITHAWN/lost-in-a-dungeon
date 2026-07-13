// Design Pattern: Strategy — Guard (+10 defense, no mana cost, no dodge chance)
public class DefendGuard implements DefendStrategy {
    @Override
    public double getDefenseIncrease() {
        return 10.0;
    }

    @Override
    public int getEvadeChance() {
        return 0;
    }

    @Override
    public double getManaCost() {
        return 0.0;
    }

    @Override
    public String printDefend(Character character) {

        return (character.getType() + " used Guard.\n");
    }
}
