import javax.swing.JTextArea;

// Design Pattern: State — one-time setup; builds the dungeon and initialises inventory
public class StateSetup implements GameStateInterface {
    private boolean setupDone = false; // guard so setup only runs once per game

    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        if (!setupDone) {
            GamePrint.setupGame(console);
            setup(context, console);
            GamePrint.gameIntroduction(console);
            setupDone = true;
        }
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        return new StateInGameMenu();
    }

    // Constructs player, dungeon, inventory, and hands out 3 starting items
    private void setup(GameContext context, JTextArea console) {
        context.dungeonCreator = new DungeonBuilder();
        context.player = new Player(context.playerName, context.playerAffinity);
        context.dungeon = context.dungeonCreator
                .setDungeonMap(5)
                .generatePlayerLocation(context.dungeonCreator.setRandomCoords(), context.player)
                .initializeDungeon();
        context.invMan = new InventoryManager();
        context.inv = new Inventory();
        context.inv.addItem((new ItemFactory()).generateItem());
        context.inv.addItem((new ItemFactory()).generateItem());
        context.inv.addItem((new ItemFactory()).generateItem());
        context.inv.printInventory(console);
    }
}
