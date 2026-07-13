import javax.swing.JTextArea;

// Design Pattern: State — inventory list view; numeric input selects an item, A returns
public class StateInventory implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        context.inv.printInventory(console);
        console.append("A. Return\n");
        console.append("B. View equipped armor and weapon\n");
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        switch (input.toUpperCase()) {
            case "A":
                return context.previousState;
            case "B":
                context.inv.showCurrentEquipables(console);
                return this;
            default:
                if (context.inv.doesItemExist(input)) {
                    context.itemKey = input;
                    context.currentItem = context.inv.getItem(input);
                    return new StateInventoryItem();
                } else {
                    console.append(GamePrint.invalidGUIInputError());
                    return this;
                }
        }
    }
}
