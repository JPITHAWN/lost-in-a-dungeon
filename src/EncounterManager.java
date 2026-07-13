import java.util.Random;
import javax.swing.JTextArea;

// Triggers a random event after each player move.
// 70% chance of combat, 30% chance of free loot.
public class EncounterManager {

    public EncounterManager() {}

    // Returns state_CombatRoot for a combat encounter, or state_Explore after loot
    public GameStateInterface randomEncounter(Player player, Inventory inv, JTextArea console) {
        if (new Random().nextInt(1, 101) <= 70) {
            return new StateCombatRoot();
        } else {
            Item randomitem = (new ItemFactory()).generateItem();
            inv.addItem(randomitem);
            console.append("Random loot found!\n");
            console.append("Found a " + randomitem.getItemName() + "\n");
            return new StateExplore();
        }
    }
}
