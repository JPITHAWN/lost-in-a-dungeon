// Design Pattern: Strategy (interface for defensive moves)
// Concrete implementations are plugged into combatSystem.defend() at runtime.
public interface DefendStrategy {
    double getDefenseIncrease(); // temporary defense bonus for this turn (0 = no bonus)
    int getEvadeChance();        // % chance to fully dodge next attack (0 = no dodge)
    double getManaCost();        // mana consumed when this move is used
    String printDefend(Character character); // combat log description
}
