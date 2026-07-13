import javax.swing.JTextArea;

// Equipable item that boosts the player's attack power.
// If the weapon's affinity matches the player's, the bonus attack is also applied.
public class Weapon extends Item implements Equipable {
    private AffinityLogic aff;
    private double att;       // base attack bonus
    private double bonusatt;  // extra attack for matching affinity

    public Weapon(String name, AffinityLogic aff, double att, double bonusatt) {
        super(name, "Weapon");
        this.aff = aff;
        this.att = att;
        this.bonusatt = bonusatt;
    }

    @Override
    public void printItemInfo() {
        System.out.println(getItemName());
        System.out.println(">+ " + att + " attack power.");
        System.out.println(">[WEAPON BONUS] + " + bonusatt + " more attack power to " + aff.name() + " users.");
    }

    @Override
    public void printItemInfo(JTextArea console) {
        console.append(getItemName() + "\n");
        console.append(">+ " + att + " attack power.\n");
        console.append(">[WEAPON BONUS] + " + bonusatt + " more attack power to " + aff.name() + " users.\n");
    }

    @Override
    public void equip(Player player) {
        if (player.getAffinity() == aff) {
            player.setAttackPower(player.getAttackPower() + att + bonusatt);
        } else {
            player.setAttackPower(player.getAttackPower() + att);
        }
    }

    @Override
    public void unequip(Player player) {
        if (player.getAffinity() == aff) {
            player.setAttackPower(player.getAttackPower() - att - bonusatt);
        } else {
            player.setAttackPower(player.getAttackPower() - att);
        }
    }
}
