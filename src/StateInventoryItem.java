import javax.swing.JTextArea;

// Design Pattern: State — item detail view; allows equip, unequip, consume, or return
public class StateInventoryItem implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        context.currentItem.printItemInfo(console);
        GamePrint.inventoryItem(console);
        console.append("Enter choice (1-4): ");
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        console.append(input + "\n");
        switch (input) {
            case "1":
                context.invMan.equip(context.itemKey, context.player, context.inv, console);
                return new StateInventory();
            case "2":
                context.invMan.unequip(context.itemKey, context.player, context.inv, console);
                return new StateInventory();
            case "3":
                context.invMan.consume(context.itemKey, context.player, context.inv, console);
                return new StateInventory();
            case "4":
                return new StateInventory();
            default:
                console.append(GamePrint.invalidGUIInputError());
                return this;
        }
    }
}
