// Design Pattern: Strategy (interface for special abilities)
// Concrete implementations are plugged into combatSystem.ability() at runtime.
// If the character lacks enough mana the ability fails and the turn is forfeited.
public interface AbilityStrategy {
    double getAttackIn();  // flat attack power increase (0 if not boosting attack)
    double getHealthIn();  // flat health restore (0 if not healing)
    double getManaCost();  // mana consumed; ability fails if magic power < this
    double getElusionIn(); // flat elusion increase (0 if not boosting elusion)
    String printAbility(Character character); // combat log description
}
