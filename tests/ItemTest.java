import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ItemTest {

    @Test
    void testPotionCreation() {
        ItemFactory itemF = new ItemFactory();
        itemF.setItemGrade(0);
        assertEquals("Low-grade Health Potion", itemF.setPotion(0).getItemName());
        itemF.setItemGrade(1);
        assertEquals("Medium-grade Health Potion", itemF.setPotion(0).getItemName());

        itemF.setItemGrade(1);
        assertEquals("Medium-grade Mana Potion", itemF.setPotion(1).getItemName());
        itemF.setItemGrade(2);
        assertEquals("High-grade Mana Potion", itemF.setPotion(1).getItemName());
    }

    @Test
    void testArmorCreation() {
        ItemFactory itemF = new ItemFactory();
        itemF.setItemGrade(0);
        assertEquals("Low-grade Giant Terraworm Armor", itemF.setArmor(0).getItemName());
        itemF.setItemGrade(1);
        assertEquals("Medium-grade SkyDragon's Scale Armor", itemF.setArmor(2).getItemName());
        itemF.setItemGrade(2);
        assertEquals("High-grade Blinding Crystal Armor", itemF.setArmor(4).getItemName());
    }

    @Test
    void testWeaponCreation() {
        ItemFactory itemF = new ItemFactory();
        itemF.setItemGrade(0);
        assertEquals("Low-grade Great Sword", itemF.setWeapon(0).getItemName());
        itemF.setItemGrade(1);
        assertEquals("Medium-grade Long Bow", itemF.setWeapon(2).getItemName());
        itemF.setItemGrade(2);
        assertEquals("High-grade Magic Orb", itemF.setWeapon(4).getItemName());
    }

    @Test
    void testConsumeable() {
        ItemFactory itemF = new ItemFactory();
        itemF.setItemGrade(0);
        Potion healthpotion = (Potion) itemF.setPotion(0); // low-grade health potion (+25)
        Player player = new Player("John Doe", new AffEARTHGROWLER());

        double currentHealth = player.getHealth();
        healthpotion.consume(player);
        assertEquals(currentHealth + 25.0, player.getHealth());

        Potion manapotion = (Potion) itemF.setPotion(1); // low-grade mana potion (+25)
        double currentMana = player.getMagicPower();
        manapotion.consume(player);
        assertEquals(currentMana + 25.0, player.getMagicPower());
    }

    @Test
    void testEquipableArmor() {
        ItemFactory itemF = new ItemFactory();
        itemF.setItemGrade(0);
        Armor armor = (Armor) itemF.setArmor(0); // EARTHGROWLER affinity armor

        // Matching affinity: gets base (5) + bonus (3) = +8 defense
        Player player1 = new Player("John Doe", new AffEARTHGROWLER());
        double tempDef1 = player1.getDefense();
        armor.equip(player1);
        assertEquals(tempDef1 + 8.0, player1.getDefense());
        armor.unequip(player1);
        assertEquals(tempDef1, player1.getDefense());

        // Mismatched affinity: gets base only = +5 defense
        Player player2 = new Player("John Doe", new AffBLAZEKIN());
        double tempDef2 = player2.getDefense();
        armor.equip(player2);
        assertEquals(tempDef2 + 5.0, player2.getDefense());
        armor.unequip(player2);
        assertEquals(tempDef2, player2.getDefense());
    }

    @Test
    void testEquipableWeapon() {
        ItemFactory itemF = new ItemFactory();
        itemF.setItemGrade(0);
        Weapon weapon = (Weapon) itemF.setWeapon(0); // EARTHGROWLER affinity weapon

        // Matching affinity: gets base (5) + bonus (3) = +8 attack
        Player player1 = new Player("John Doe", new AffEARTHGROWLER());
        double tempAtt1 = player1.getAttackPower();
        weapon.equip(player1);
        assertEquals(tempAtt1 + 8.0, player1.getAttackPower());
        weapon.unequip(player1);
        assertEquals(tempAtt1, player1.getAttackPower());

        // Mismatched affinity: gets base only = +5 attack
        Player player2 = new Player("John Doe", new AffBLAZEKIN());
        double tempAtt2 = player2.getAttackPower();
        weapon.equip(player2);
        assertEquals(tempAtt2 + 5.0, player2.getAttackPower());
        weapon.unequip(player2);
        assertEquals(tempAtt2, player2.getAttackPower());
    }
}
