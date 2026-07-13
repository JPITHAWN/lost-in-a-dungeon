import javax.swing.JTextArea;

// Design Pattern: State — defend selection sub-state
public class StateCombatDefend implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        CombatPrint.instructionsDefend(console);
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        console.append(input + "\n");
        context.combatType = "defend";
        switch (input) {
            case "1": context.playerMove = "defendG"; return new StateCombatResolve();
            case "2": context.playerMove = "defendH"; return new StateCombatResolve();
            case "3": context.playerMove = "defendE"; return new StateCombatResolve();
            case "4": return new StateCombatRoot();
            default:
                console.append(GamePrint.invalidGUIInputError());
                return this;
        }
    }
}
