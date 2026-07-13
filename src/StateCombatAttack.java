import javax.swing.JTextArea;

// Design Pattern: State — attack selection sub-state
public class StateCombatAttack implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        CombatPrint.instructionsAttack(console);
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        console.append(input + "\n");
        context.combatType = "attack";
        switch (input) {
            case "1": context.playerMove = "attackB"; return new StateCombatResolve();
            case "2": context.playerMove = "attackH"; return new StateCombatResolve();
            case "3": context.playerMove = "attackC"; return new StateCombatResolve();
            case "4": return new StateCombatRoot();
            default:
                console.append(GamePrint.invalidGUIInputError());
                return this;
        }
    }
}
