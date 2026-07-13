// Shared data bag threaded through every state call.
// Because state objects are stateless, all persistent game data lives here.
public class GameContext {
    public Player player;
    public Enemy enemy;           // null when not in combat
    public String playerName;
    public Character playerAffinity;
    public String playerMove;     // combat action chosen by the player
    public String combatType;     // "attack", "defend", "ability", or "flee"
    public InventoryManager invMan;
    public Inventory inv;
    public Item currentItem;      // item currently selected in inventory
    public String itemKey;        // inventory key of the selected item
    public DungeonBuilder dungeonCreator;
    public Dungeon dungeon;
    public MovementManager moveMan;
    public EncounterManager encMan;
    public GameStateInterface previousState;
    
    public GameContext() {
        this.moveMan = new MovementManager();
        this.encMan = new EncounterManager();
    }
}
