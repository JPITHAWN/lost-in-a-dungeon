import java.util.HashMap;
import javax.swing.JTextArea;

// Stores the player's items and tracks which armor and weapon are equipped.
// Only one armor and one weapon can be equipped at a time.
public class Inventory {
    private boolean isthereEquippedArmor;
    private boolean isthereEquippedWeapon;
    private String equippedArmorKey;
    private String equippedWeaponKey;
    private Armor equippedArmor;
    private Weapon equippedWeapon;
    private HashMap<String, Item> inventory = new HashMap<>();
    private int itemId = 0; // auto-incrementing key for each new item

    public Inventory() {}

    // Adds an item with an auto-incremented string key ("1", "2", ...)
    public void addItem(Item item) {
        itemId += 1;
        inventory.put(Integer.toString(itemId), item);
    }

    public Item getItem(String choice) {
        return inventory.get(choice);
    }

    public boolean doesItemExist(String id) {
        return inventory.containsKey(id);
    }

    // Removes a consumed potion from the inventory
    private void deleteItem(String id) {
        if (inventory.containsKey(id)) {
            inventory.remove(id);
        }
    }

    public void printInventory(JTextArea console) {
        console.append("Player Inventory: \n");
        if (!inventory.isEmpty()) {
            inventory.forEach((key, value) -> {
                console.append(key + ". " + value.getItemName() + "\n");
            });
        } else {
            console.append("Currently no items in inventory.\n");
        }
    }

    // Equips armor only if no armor is currently equipped
    public void equipArmor(String key, Player player) {
        if (!isthereEquippedArmor) {
            equippedArmorKey = key;
            equippedArmor = (Armor) inventory.get(key);
            equippedArmor.equip(player);
            isthereEquippedArmor = true;
        }
    }

    // Equips weapon only if no weapon is currently equipped
    public void equipWeapon(String key, Player player) {
        if (!isthereEquippedWeapon) {
            equippedWeaponKey = key;
            equippedWeapon = (Weapon) inventory.get(key);
            equippedWeapon.equip(player);
            isthereEquippedWeapon = true;
        }
    }

    // Unequips armor only if the specified key is the one currently equipped
    public void unequipArmor(String key, Player player) {
        if (isthereEquippedArmor && equippedArmorKey.equals(key)) {
            equippedArmor.unequip(player);
            equippedArmorKey = "";
            equippedArmor = null;
            isthereEquippedArmor = false;
        }
    }

    // Unequips weapon only if the specified key is the one currently equipped
    public void unequipWeapon(String key, Player player) {
        if (isthereEquippedWeapon && equippedWeaponKey.equals(key)) {
            equippedWeaponKey = "";
            equippedWeapon.unequip(player);
            equippedWeapon = null;
            isthereEquippedWeapon = false;
        }
    }

    // Consumes and removes a potion by its inventory key
    public void consumePotion(String key, Player player) {
        if (inventory.get(key).getItemType().equals("Potion")) {
            Potion potion = (Potion) inventory.get(key);
            potion.consume(player);
            deleteItem(key);
        }
    }

    public void showCurrentEquipables(JTextArea console) {
        if (isthereEquippedArmor) {
            console.append("Equipped Armor: " + equippedArmorKey + ". " + equippedArmor.getItemName() + "\n");
        }
        if (isthereEquippedWeapon) {
            console.append("Equipped Weapon: " + equippedWeaponKey + ". " + equippedWeapon.getItemName() + "\n");
        }
        if (!isthereEquippedArmor && !isthereEquippedWeapon) {
            console.append("No armor nor weapon equipped.\n");
        }
    }

    // Getters
    public Armor getEquippedArmor()       { return equippedArmor; }
    public Weapon getEquippedWeapon()     { return equippedWeapon; }
    public String getEquippedArmorKey()   { return equippedArmorKey; }
    public String getEquippedWeaponKey()  { return equippedWeaponKey; }
    public boolean isthereEquippedArmor() { return isthereEquippedArmor; }
    public boolean isthereEquippedWeapon(){ return isthereEquippedWeapon; }
}
