import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {

    @Test
    void addItemToInventory() {
        Inventory inv = new Inventory();
        ItemFactory itemF = new ItemFactory();

        itemF.setItemGrade(0);
        inv.addItem(itemF.setPotion(0)); // key "1"
        assertTrue(inv.doesItemExist("1"));
        assertEquals("Low-grade Health Potion", inv.getItem("1").getItemName());

        itemF.setItemGrade(0);
        inv.addItem(itemF.setArmor(0)); // key "2"
        assertTrue(inv.doesItemExist("2"));
        assertEquals("Low-grade Giant Terraworm Armor", inv.getItem("2").getItemName());

        itemF.setItemGrade(0);
        inv.addItem(itemF.setWeapon(0)); // key "3"
        assertTrue(inv.doesItemExist("3"));
        assertEquals("Low-grade Great Sword", inv.getItem("3").getItemName());
    }

    @Test
    void isConsumableRemoved() {
        Inventory inv = new Inventory();
        ItemFactory itemF = new ItemFactory();
        itemF.setItemGrade(0);
        inv.addItem(itemF.setPotion(0));
        assertTrue(inv.doesItemExist("1"));
        inv.consumePotion("1", new Player("John Doe", new AffEARTHGROWLER()));
        assertFalse(inv.doesItemExist("1")); // consumed items are removed
    }

    @Test
    void isOnlyOneArmorEquipped() {
        Inventory inv = new Inventory();
        ItemFactory itemF = new ItemFactory();
        Player player = new Player("John Doe", new AffEARTHGROWLER());
        itemF.setItemGrade(0);
        inv.addItem(itemF.setArmor(0));
        inv.addItem(itemF.setArmor(1));
        inv.addItem(itemF.setArmor(2));

        // Case 1: equip first armor
        inv.equipArmor("1", player);
        assertEquals(inv.getItem("1").getItemName(), inv.getEquippedArmor().getItemName());
        assertEquals("1", inv.getEquippedArmorKey());

        // Case 2: trying to equip a second armor while one is equipped — first stays on
        inv.equipArmor("2", player);
        assertEquals(inv.getItem("1").getItemName(), inv.getEquippedArmor().getItemName());
        assertEquals("1", inv.getEquippedArmorKey());

        // Case 3: unequip first, then equip second
        inv.unequipArmor("1", player);
        inv.equipArmor("2", player);
        assertEquals(inv.getItem("2").getItemName(), inv.getEquippedArmor().getItemName());
        assertEquals("2", inv.getEquippedArmorKey());
    }

    @Test
    void isOnlyOneWeaponEquipped() {
        Inventory inv = new Inventory();
        ItemFactory itemF = new ItemFactory();
        Player player = new Player("John Doe", new AffEARTHGROWLER());
        itemF.setItemGrade(0);
        inv.addItem(itemF.setWeapon(0));
        inv.addItem(itemF.setWeapon(1));
        inv.addItem(itemF.setWeapon(2));

        // Case 1: equip first weapon
        inv.equipWeapon("1", player);
        assertEquals(inv.getItem("1").getItemName(), inv.getEquippedWeapon().getItemName());
        assertEquals("1", inv.getEquippedWeaponKey());

        // Case 2: trying to equip a second weapon while one is equipped — first stays on
        inv.equipWeapon("2", player);
        assertEquals(inv.getItem("1").getItemName(), inv.getEquippedWeapon().getItemName());
        assertEquals("1", inv.getEquippedWeaponKey());

        // Case 3: unequip first, then equip second
        inv.unequipWeapon("1", player);
        inv.equipWeapon("2", player);
        assertEquals(inv.getItem("2").getItemName(), inv.getEquippedWeapon().getItemName());
        assertEquals("2", inv.getEquippedWeaponKey());
    }
}
