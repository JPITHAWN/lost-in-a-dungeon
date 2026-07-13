// Interface for items that can be consumed (Potion).
// Consuming applies an effect to the player and removes the item from inventory.
public interface Consumable {
    void consume(Player player);
}
