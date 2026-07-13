// Interface for items that can be equipped (Armor, Weapon).
// equip/unequip modify the player's stats directly.
public interface Equipable {
    void equip(Player player);
    void unequip(Player player);
}
