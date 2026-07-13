import java.util.Random;

// Design Pattern: Factory
// Generates random Item instances (Potion, Armor, Weapon) with randomised grade.
// Also exposes individual item setters for direct use in tests.
public class ItemFactory {
    // Item pools — index matches the affinity ordinal for armor and weapon
    private String[] potionPool    = {"Health Potion", "Mana Potion"};
    private String[] potionTypePool = {"health", "mana"};
    private String[] armorPool     = {"Giant Terraworm Armor", "Inferno Flame Armor",
                                      "SkyDragon's Scale Armor", "Sea's Calling Armor",
                                      "Blinding Crystal Armor", "Raven's Cloak Armor"};
    private String[] weaponPool    = {"Great Sword", "Wizard's Wand", "Long Bow",
                                      "Staff", "Magic Orb", "Spear"};
    private String[] gradePool     = {"Low-grade", "Medium-grade", "High-grade"};

    private Random randItem  = new Random();
    private int    multiplier = 0;   // 1/2/3 based on grade — scales stat values
    private String grade      = null;
    private AffinityLogic aff = null;
    private Item item;

    public ItemFactory() {}

    // Returns a fully random item with a random grade and random type
    public Item generateItem() {
        setItemGrade(randomiser(0, 3));
        switch (randomiser(1, 4)) {
            case 1 -> item = setPotion(randomiser(0, 2));
            case 2 -> item = setWeapon(randomiser(0, 6));
            case 3 -> item = setArmor(randomiser(0, 6));
        }
        return item;
    }

    // Sets grade and its stat multiplier (grade 0=Low → multiplier 1, etc.)
    public void setItemGrade(int choice) {
        multiplier = choice + 1;
        grade = gradePool[choice];
    }

    public Item setPotion(int choice) {
        return new Potion(grade + " " + potionPool[choice], potionTypePool[choice], 25.0 * multiplier);
    }

    public Item setArmor(int choice) {
        setEquipableAffinity(choice + 1);
        return new Armor(grade + " " + armorPool[choice], aff, 5 * multiplier, 3 * multiplier);
    }

    public Item setWeapon(int choice) {
        setEquipableAffinity(choice + 1);
        return new Weapon(grade + " " + weaponPool[choice], aff, 5 * multiplier, 3 * multiplier);
    }

    // Maps a 1-based choice to the corresponding affinityLogic enum constant
    private void setEquipableAffinity(int choice) {
        switch (choice) {
            case 1 -> aff = AffinityLogic.EARTHGROWLER;
            case 2 -> aff = AffinityLogic.BLAZEKIN;
            case 3 -> aff = AffinityLogic.SKYDWELLER;
            case 4 -> aff = AffinityLogic.AQUAMANCER;
            case 5 -> aff = AffinityLogic.LUMENATOR;
            case 6 -> aff = AffinityLogic.SHADOWLING;
        }
    }

    private int randomiser(int start, int lim) {
        return randItem.nextInt(start, lim);
    }
}
