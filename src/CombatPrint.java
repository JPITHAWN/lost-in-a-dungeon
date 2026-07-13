import javax.swing.JTextArea;

// Prints combat-related output to the GUI console.
// Reads results from the CombatResult returned by combatManager.move().
public class CombatPrint {

    public static void instructionsCombat(JTextArea console) {
        console.append("\nActions:\n");
        console.append("1. Attack\n2. Defend\n3. Ability\n4. Inventory\n5. Flee\n6. View stats\n");
        console.append(GamePrint.enterGUIChoice(6));
    }

    public static void instructionsAttack(JTextArea console) {
        console.append("\nAttacks:\n");
        console.append("1. Basic\n");
        console.append("2. Heavy\n");
        console.append("3. Critical\n");
        console.append("4. <- Return\n");
        console.append(GamePrint.enterGUIChoice(4));
    }

    public static void instructionsDefend(JTextArea console) {
        console.append("\nDefenses:\n");
        console.append("1. Guard\n");
        console.append("2. Harden\n");
        console.append("3. Evade\n");
        console.append("4. <- Return\n");
        console.append(GamePrint.enterGUIChoice(4));
    }

    public static void instructionsAbility(JTextArea console) {
        console.append("\nAbilities:\n");
        console.append("1. Bestow upon me strength\n");
        console.append("2. Coward's Blessing\n");
        console.append("3. Gift of Vigor\n");
        console.append("4. <- Return\n");
        console.append(GamePrint.enterGUIChoice(4));
    }

    // Prints the outcome of a combat action using the returned CombatResult
    public static void printCombatResult(String combatType, String action, Character attacker,
            Character receiver, JTextArea console, CombatResult result) {
        console.append(result.moveInfo);
        switch (combatType) {
            case "attack" -> {
                if (result.attackHit) {
                    double mult = AffinityLogic.getMultiplier(
                            attacker.getAffinity(), receiver.getAffinity());
                    if (mult == 1.2) {
                        console.append(attacker.getType() + " was effective. ");
                    } else if (mult == 0.8) {
                        console.append(attacker.getType() + " was not effective. ");
                    }
                    console.append(attacker.getType() + " dealt [" + result.totalAttack
                            + "] damage to the " + receiver.getType() + ". ");
                    console.append(" Current " + receiver.getType() + " health is ["
                            + receiver.getHealth() + "].\n");
                } else {
                    console.append(attacker.getType() + " attack missed.\n");
                }
            }
            case "defend" -> {
                if (action.equals("defendE")) {
                    if (result.evadeTrue) {
                        console.append("\nThe all-seeing seer of war guides you in your battle. "
                                + attacker.getType() + " will successfully evade the next attack.\n");
                    } else {
                        console.append("Fortune is not on your side, " + attacker.getType()
                                + ". Evade was not cast.\n");
                    }
                } else {
                    console.append("\n" + attacker.getType() + " current defense is now ["
                            + attacker.getDefense() + "].\n");
                    if (action.equals("defendH")) {
                        console.append("\n" + attacker.getType() + " magic power is now ["
                                + attacker.getMagicPower() + "].\n");
                    }
                }
            }
            case "ability" -> {
                if (result.manaLow) {
                    console.append("Low Mana. Turn is forfeited.\n");
                }
            }
            case "flee" -> {}
        }
    }
}
