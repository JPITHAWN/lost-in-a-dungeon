import javax.swing.JTextArea;

// Design Pattern: State — opening screen; any key press advances to name entry
public class StateIntroduction implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        console.append("Welcome to the Dungeon Game!\n");
        console.append("Press any key to continue...\n");
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        return new StatePlayerName();
    }
}
