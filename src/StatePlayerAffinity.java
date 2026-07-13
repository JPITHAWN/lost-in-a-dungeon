import javax.swing.JTextArea;

// Design Pattern: State — collects affinity choice via affinityFactory; rejects invalid input
public class StatePlayerAffinity implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        GamePrint.instructionsAffinity(console);
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        console.append(input + "\n");
        context.playerAffinity = AffinityFactory.setAffinity(input);
        if (context.playerAffinity == null) {
            console.append(GamePrint.invalidGUIInputError());
            return this;
        } else {
            return new StateSetup();
        }
    }
}
