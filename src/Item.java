import javax.swing.JTextArea;

// Base class for all items. Stores the item's name and type label.
// Subclasses (Potion, Armor, Weapon) override printItemInfo for their details.
public class Item implements ItemInterface {
    private String name;
    private String itemType; // "Potion", "Armor", or "Weapon"

    public Item(String name, String itemType) {
        this.name = name;
        this.itemType = itemType;
    }

    public String getItemType() { return itemType; }
    public String getItemName() { return name; }

    // Base implementation — subclasses override with full item details
    public void printItemInfo() {
        System.out.println();
    }

    public void printItemInfo(JTextArea console) {
        console.append("\n");
    }
}
