import javax.swing.JTextArea;

// Design Pattern: State — root combat menu; routes to attack/defend/ability sub-states
public class StateCombatRoot implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        CombatPrint.instructionsCombat(console);
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        console.append(input + "\n");
        context.combatType = null;
        switch (input) {
            case "1":
                return new StateCombatAttack();
            case "2":
                return new StateCombatDefend();
            case "3":
                return new StateCombatAbility();
            case "4":
                context.previousState = this;
                return new StateInventory();

            case "5":
                // Flee succeeds if player elusion > enemy elusion
                if (!CombatSystem.flee(context.player.getElusion(), context.enemy.getElusion())) {
                    console.append("Retreated successfully..");
                    context.enemy = null;
                    return new StateInGameMenu();
                } else {
                    console.append("Retreat failed..");
                    context.combatType = "flee";
                    context.playerMove = "flee";
                    return new StateCombatResolve();
                }
            case "6":
                console.append("\n      P    E" );
                console.append("\nAff: " + context.player.getAffinity().name()+" "+context.enemy.getAffinity().name());
                console.append("\nHP : " + context.player.getHealth()+" "+context.enemy.getHealth());
                console.append("\nAP : " + context.player.getAttackPower()+" "+context.enemy.getAttackPower());
                console.append("\nMP : " + context.player.getMagicPower()+" "+context.enemy.getMagicPower());
                console.append("\nDEF: " + context.player.getDefense()+" "+context.enemy.getDefense());
                console.append("\nELU: " + context.player.getElusion()+" "+context.enemy.getElusion() + "\n");
                return this;
            default:
                console.append(GamePrint.invalidGUIInputError());
                return this;
        }
    }
}
