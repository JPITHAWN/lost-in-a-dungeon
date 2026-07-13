import javax.swing.JTextArea;

// Equipable item that boosts the player's defense.
// If the armor's affinity matches the player's, the bonus defense is also applied.
public class Armor extends Item implements Equipable {
    private AffinityLogic aff;
    private double def;       // base defense bonus
    private double bonusdef;  // extra defense for matching affinity

    public Armor(String name, AffinityLogic aff, double def, double bonusdef) {
        super(name, "Armor");
        this.aff = aff;
        this.def = def;
        this.bonusdef = bonusdef;
    }

    @Override
    public void printItemInfo(JTextArea console) {
        console.append(getItemName() + "\n");
        console.append(">+ " + def + " defense.\n");
        console.append(">[ARMOR BONUS] + " + bonusdef + " more defense to " + aff.name() + " users.\n");
    }

    @Override
    public void equip(Player player) {
        if (player.getAffinity() == aff) {
            player.setDefense(player.getDefense() + def + bonusdef);
        } else {
            player.setDefense(player.getDefense() + def);
        }
    }

    @Override
    public void unequip(Player player) {
        if (player.getAffinity() == aff) {
            player.setDefense(player.getDefense() - def - bonusdef);
        } else {
            player.setDefense(player.getDefense() - def);
        }
    }
}
