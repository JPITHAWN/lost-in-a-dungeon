import javax.swing.JTextArea;

// Design Pattern: State (interface)
// All game states implement this. Game holds one reference at a time and
// replaces it with whatever state each method returns, driving transitions.
public interface GameStateInterface {
    // Called after each input cycle to render the current state's prompt
    GameStateInterface display(GameContext context, JTextArea console);
    // Called with the player's input text; returns the next state
    GameStateInterface handleInput(String input, GameContext context, JTextArea console);
}
