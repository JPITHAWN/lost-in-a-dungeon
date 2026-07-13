import javax.swing.JTextArea;

// Design Pattern: State — main hub menu between dungeon actions
public class StateInGameMenu implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        GamePrint.instructionsInGameMenu(console);
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        console.append(input + "\n");
        switch (input) {
            case "1":
                return new StateExplore();
            case "2":
                context.previousState = this;
                return new StateInventory();
            case "3":
                context.player.printStats(console);
                return this;
            case "4":
                context.dungeon.printMap(console);
                return this;
            case "5": return new StateQuit();
            default:
                console.append(GamePrint.invalidGUIInputError());
                return this;
        }
    }
}
