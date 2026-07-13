import javax.swing.JTextArea;

// Design Pattern: State — terminal state; any key press exits the application
public class StateQuit implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        console.append("Exiting Game..Press any button to exit..\n");
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        System.exit(0);
        return this;
    }
}
