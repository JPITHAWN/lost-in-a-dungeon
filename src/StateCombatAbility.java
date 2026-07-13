import javax.swing.JTextArea;

// Design Pattern: State — ability selection sub-state
public class StateCombatAbility implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        CombatPrint.instructionsAbility(console);
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        console.append(input + "\n");
        context.combatType = "ability";
        switch (input) {
            case "1": context.playerMove = "abilityA"; return new StateCombatResolve();
            case "2": context.playerMove = "abilityE"; return new StateCombatResolve();
            case "3": context.playerMove = "abilityH"; return new StateCombatResolve();
            case "4": return new StateCombatRoot();
            default:
                console.append(GamePrint.invalidGUIInputError());
                return this;
        }
    }
}
