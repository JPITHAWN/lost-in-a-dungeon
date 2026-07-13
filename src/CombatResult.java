// Immutable result returned by each combatSystem action.
// Replaces the static mutable fields that combatSystem previously used as output.
public class CombatResult {
    public final String  moveInfo;
    public final double  totalAttack;
    public final boolean attackHit;
    public final boolean evadeTrue;
    public final boolean manaLow;

    public CombatResult(String moveInfo, double totalAttack,
                        boolean attackHit, boolean evadeTrue, boolean manaLow) {
        this.moveInfo    = moveInfo;
        this.totalAttack = totalAttack;
        this.attackHit   = attackHit;
        this.evadeTrue   = evadeTrue;
        this.manaLow     = manaLow;
    }
}
