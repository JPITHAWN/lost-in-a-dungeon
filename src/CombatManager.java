import java.util.ArrayList;
import java.util.List;

// Routes combat action strings to combatSystem calls and provides the enemy AI.
// Returns a CombatResult so callers have full context for display without shared state.
public class CombatManager {

    // Enemy AI move pool — weighted: abilities appear 2x, attacks 3x, defends 3x
    private static final List<String> AIMoveList = new ArrayList<>(
            List.of("abilityA", "abilityA", "attackB", "attackH", "attackC",
                    "defendE", "defendG", "defendH"));

    // Executes the named action for attacker against receiver, returning the result
    public static CombatResult move(String action, Character attacker, Character receiver) {
        switch (action) {
            case "attackB" -> {
                return CombatSystem.attack(attacker, receiver, new AttackBasic(),
                        CombatSystem.chanceCalc(new AttackBasic().getAccuracy()));
            }
            case "attackH" -> {
                return CombatSystem.attack(attacker, receiver, new AttackHeavy(),
                        CombatSystem.chanceCalc(new AttackHeavy().getAccuracy()));
            }
            case "attackC" -> {
                return CombatSystem.attack(attacker, receiver, new AttackCritical(),
                        CombatSystem.chanceCalc(new AttackCritical().getAccuracy()));
            }
            case "defendE" -> {
                return CombatSystem.defend(attacker, new DefendEvade(),
                        CombatSystem.chanceCalc(new DefendEvade().getEvadeChance()));
            }
            case "defendG" -> {
                return CombatSystem.defend(attacker, new DefendGuard(),
                        CombatSystem.chanceCalc(new DefendGuard().getEvadeChance()));
            }
            case "defendH" -> {
                return CombatSystem.defend(attacker, new DefendHarden(),
                        CombatSystem.chanceCalc(new DefendHarden().getEvadeChance()));
            }
            case "abilityA" -> {
                return CombatSystem.ability(attacker, new AbilityAttack());
            }
            case "abilityH" -> {
                return CombatSystem.ability(attacker, new AbilityHealth());
            }
            case "abilityE" -> {
                return CombatSystem.ability(attacker, new AbilityElusion());
            }
            default -> {
                return new CombatResult("", 0, false, false, false);
            }
        }
    }

    // Returns the action string at the given index from the AI move pool
    public static String enemyAlgorithm(int move) {
        return AIMoveList.get(move);
    }

    // Returns the combat category for a given AI move index (used by combatPrint)
    public static String getCombatType(int move) {
        if (move <= 1)
            return "ability";
        else if (move <= 4)
            return "attack";
        else
            return "defend";
    }
}
