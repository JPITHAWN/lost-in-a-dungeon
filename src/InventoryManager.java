import javax.swing.JTextArea;

// Processes equip/unequip/consume actions from the inventory UI states,
// providing user-facing feedback for each outcome.
public class InventoryManager {

    public InventoryManager() {}

    // Routes equip request based on item type; guards against double-equipping
    public void equip(String key, Player player, Inventory inv, JTextArea console) {
        String itemType = inv.getItem(key).getItemType();
        switch (itemType) {
            case "Armor" -> {
                if (!inv.isthereEquippedArmor()) {
                    inv.equipArmor(key, player);
                    console.append("Armor successfully equipped.\n");
                } else if (inv.getEquippedArmorKey().equals(key)) {
                    console.append("Cannot equip an already equipped armor.\n");
                } else {
                    console.append("Unequip existing armor before equipping a new one.\n");
                }
            }
            case "Weapon" -> {
                if (!inv.isthereEquippedWeapon()) {
                    inv.equipWeapon(key, player);
                    console.append("Weapon successfully equipped.\n");
                } else if (inv.getEquippedWeaponKey().equals(key)) {
                    console.append("Cannot equip an already equipped weapon.\n");
                } else {
                    console.append("Unequip existing weapon before equipping a new one.\n");
                }
            }
            case "Potion" -> console.append("Cannot equip potion.\n");
        }
    }

    // Routes unequip request based on item type; guards against unequipping wrong item
    public void unequip(String key, Player player, Inventory inv, JTextArea console) {
        String itemType = inv.getItem(key).getItemType();
        switch (itemType) {
            case "Armor" -> {
                if (inv.isthereEquippedArmor() && inv.getEquippedArmorKey().equals(key)) {
                    inv.unequipArmor(key, player);
                    console.append("Armor successfully unequipped.\n");
                } else if (!inv.isthereEquippedArmor()) {
                    console.append("No armor currently equipped\n");
                } else {
                    console.append("Armor not currently equipped.\n");
                }
            }
            case "Weapon" -> {
                if (inv.isthereEquippedWeapon() && inv.getEquippedWeaponKey().equals(key)) {
                    inv.unequipWeapon(key, player);
                    console.append("Weapon successfully unequipped.\n");
                } else if (!inv.isthereEquippedWeapon()) {
                    console.append("No weapon currently equipped\n");
                } else {
                    console.append("Weapon not currently equipped.\n");
                }
            }
            case "Potion" -> console.append("Cannot unequip potion.\n");
        }
    }

    // Consumes a potion; rejects armor and weapons
    public void consume(String key, Player player, Inventory inv, JTextArea console) {
        if (inv.getItem(key).getItemType().equals("Potion")) {
            inv.consumePotion(key, player);
            console.append("Potion is consumed.\n");
        } else {
            console.append("Cannot consume armor nor weapon.\n");
        }
    }
}
