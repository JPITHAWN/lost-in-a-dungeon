// Design Pattern: Strategy (interface for attacks)
// Concrete implementations are plugged into combatSystem.attack() at runtime,
// so the combat system works identically regardless of which attack is chosen.
public interface AttackStrategy {
    double getAttackDamage(); // flat damage bonus added to attacker's base attack power
    int getAccuracy();        // hit chance percentage (0-100)
    String printAttack(Character character); // combat log description
}
