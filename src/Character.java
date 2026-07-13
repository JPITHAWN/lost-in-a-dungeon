import javax.swing.JTextArea;

// Base class for all combatants: players, enemies, and affinity templates.
// Holds the six core combat stats plus two transient per-turn stats
// (tempDefense, tempDodge) that are reset after each combat turn.
public class Character {
    private double attackPower;
    private double magicPower;
    private double health;
    private double defense;
    private double elusion;

    // Temporary stats — applied for one combat turn then cleared
    private double tempdefense = 0.0;
    private boolean tempDodge = false;

    private AffinityLogic affinity;
    private String type = null;
    private String name = null;

    public Character(AffinityLogic affinity, double attackPower, double magicPower,
            double health, double defense, double elusion) {
        this.affinity = affinity;
        this.attackPower = attackPower;
        this.magicPower = magicPower;
        this.health = health;
        this.defense = defense;
        this.elusion = elusion;
    }

    // Legacy console output (superseded by the JTextArea version below)
    public void printStats() {
        System.out.print(getType() + ": " + getName());
        System.out.print(", Affinity: " + getAffinity().name());
        System.out.print(", Health: " + getHealth());
        System.out.print(", Attack Power: " + getAttackPower());
        System.out.print(", Magic Power: " + getMagicPower());
        System.out.print(", Defense: " + getDefense());
        System.out.print(", Elusion: " + getElusion() + "\n");
    }

    public void printStats(JTextArea console) {
        console.append("\n" + getType() + ": " + getName());
        console.append("\nAffinity: " + getAffinity().name());
        console.append("\nHealth: " + getHealth());
        console.append("\nAttack Power: " + getAttackPower());
        console.append("\nMagic Power: " + getMagicPower());
        console.append("\nDefense: " + getDefense());
        console.append("\nElusion: " + getElusion() + "\n");
    }

    // Getters
    public AffinityLogic getAffinity() {
        return this.affinity;
    }

    public double getAttackPower() {
        return attackPower;
    }

    public double getMagicPower() {
        return magicPower;
    }

    public double getHealth() {
        return health;
    }

    public double getDefense() {
        return defense;
    }

    public double getElusion() {
        return elusion;
    }

    public String getType() {
        return this.type;
    }

    public String getName() {
        return this.name;
    }

    public double getTempDefense() {
        return tempdefense;
    }

    public boolean getTempDodge() {
        return tempDodge;
    }

    // Setters
    public void setAttackPower(double attackPower) {
        this.attackPower = attackPower;
    }

    public void setMagicPower(double magicPower) {
        this.magicPower = magicPower;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    public void setDefense(double defense) {
        this.defense = defense;
    }

    public void setElusion(double elusion) {
        this.elusion = elusion;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTempDefense(double tempdefense) {
        this.tempdefense = tempdefense;
    }

    public void setTempDodge(boolean tempDodge) {
        this.tempDodge = tempDodge;
    }
}
