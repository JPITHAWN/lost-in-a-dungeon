import javax.swing.JTextArea;

// Design Pattern: State (context)
// Holds the current game state and delegates every player action to it.
// processCommand is called twice per input cycle: once to handle player
// input, then again to trigger the next state's display phase.
public class Game {
    private GameStateInterface currentState;
    private GameContext context;

    public Game() {
        this.context = new GameContext();
        this.currentState = new StateIntroduction();
    }

    // isItPlayerInput=false triggers display; true triggers handleInput
    public void processCommand(String gameInput, JTextArea console, boolean isItPlayerInput) {
        if (!isItPlayerInput) {
            currentState = currentState.display(context, console);
        } else {
            currentState = currentState.handleInput(gameInput, context, console);
        }
    }
}
