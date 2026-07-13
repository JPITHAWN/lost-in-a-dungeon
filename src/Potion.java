import javax.swing.JTextArea;

// Consumable item that restores health or mana when used.
public class Potion extends Item implements Consumable {
    private String potionType; // "health" or "mana"
    private double unit;       // amount restored

    public Potion(String name, String potionType, double unit) {
        super(name, "Potion");
        this.potionType = potionType;
        this.unit = unit;
    }

    @Override
    public void printItemInfo() {
        System.out.println(getItemName());
        System.out.println(">+ " + unit + " " + potionType + ".");
    }

    @Override
    public void printItemInfo(JTextArea console) {
        console.append(getItemName() + "\n");
        console.append(">+ " + unit + " " + potionType + ".\n");
    }

    @Override
    public void consume(Player player) {
        switch (potionType) {
            case "mana"   -> player.setMagicPower(player.getMagicPower() + unit);
            case "health" -> player.setHealth(player.getHealth() + unit);
        }
    }
}
