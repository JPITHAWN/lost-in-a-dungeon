import javax.swing.JTextArea;

// Design Pattern: State — collects the player's name; rejects blank input
public class StatePlayerName implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        console.append("Input Player name: ");
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        console.append(input + "\n");
        if (input.isEmpty()) {
            console.append("Invalid Name Error: Player name cannot be empty. Please try again.\n");
            return this;
        } else {
            context.playerName = input;
            return new StatePlayerAffinity();
        }
    }
}
