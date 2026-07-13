import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CombatSystemTest {

    @Test
    void damageMultiplierAffinitiesTest() {
        // Earthgrowler matchups
        assertEquals(1.0, AffinityLogic.getMultiplier(AffinityLogic.EARTHGROWLER, AffinityLogic.EARTHGROWLER));
        assertEquals(1.2, AffinityLogic.getMultiplier(AffinityLogic.EARTHGROWLER, AffinityLogic.BLAZEKIN));
        assertEquals(1.0, AffinityLogic.getMultiplier(AffinityLogic.EARTHGROWLER, AffinityLogic.SKYDWELLER));
        assertEquals(1.2, AffinityLogic.getMultiplier(AffinityLogic.EARTHGROWLER, AffinityLogic.AQUAMANCER));
        assertEquals(0.8, AffinityLogic.getMultiplier(AffinityLogic.EARTHGROWLER, AffinityLogic.LUMENATOR));
        assertEquals(0.8, AffinityLogic.getMultiplier(AffinityLogic.EARTHGROWLER, AffinityLogic.SHADOWLING));

        // Blazekin matchups
        assertEquals(0.8, AffinityLogic.getMultiplier(AffinityLogic.BLAZEKIN, AffinityLogic.EARTHGROWLER));
        assertEquals(1.0, AffinityLogic.getMultiplier(AffinityLogic.BLAZEKIN, AffinityLogic.BLAZEKIN));
        assertEquals(1.2, AffinityLogic.getMultiplier(AffinityLogic.BLAZEKIN, AffinityLogic.SKYDWELLER));
        assertEquals(0.8, AffinityLogic.getMultiplier(AffinityLogic.BLAZEKIN, AffinityLogic.AQUAMANCER));
        assertEquals(1.0, AffinityLogic.getMultiplier(AffinityLogic.BLAZEKIN, AffinityLogic.LUMENATOR));
        assertEquals(1.2, AffinityLogic.getMultiplier(AffinityLogic.BLAZEKIN, AffinityLogic.SHADOWLING));

        // Skydweller matchups
        assertEquals(1.0, AffinityLogic.getMultiplier(AffinityLogic.SKYDWELLER, AffinityLogic.EARTHGROWLER));
        assertEquals(0.8, AffinityLogic.getMultiplier(AffinityLogic.SKYDWELLER, AffinityLogic.BLAZEKIN));
        assertEquals(1.0, AffinityLogic.getMultiplier(AffinityLogic.SKYDWELLER, AffinityLogic.SKYDWELLER));
        assertEquals(1.2, AffinityLogic.getMultiplier(AffinityLogic.SKYDWELLER, AffinityLogic.AQUAMANCER));
        assertEquals(1, 2, AffinityLogic.getMultiplier(AffinityLogic.SKYDWELLER, AffinityLogic.LUMENATOR));
        assertEquals(0.8, AffinityLogic.getMultiplier(AffinityLogic.SKYDWELLER, AffinityLogic.SHADOWLING));
    }

    @Test
    void attackTest() {
        Player player = new Player("John Doe", new AffEARTHGROWLER());
        Enemy enemy = new Enemy("Goblin", new AffEARTHGROWLER());

        // Basic attack: damage = (20.0+10.0)*1.0 - 20.0 = 10.0 → health 130 - 10 = 120
        CombatSystem.attack(player, enemy, new AttackBasic(), true);
        assertEquals(120.0, enemy.getHealth());
        CombatSystem.attack(player, enemy, new AttackBasic(), false); // miss — no change
        assertEquals(120.0, enemy.getHealth());

        // Heavy attack: damage = (20.0+15.0)*1.0 - 20.0 = 15.0 → health 120 - 15 = 105
        CombatSystem.attack(player, enemy, new AttackHeavy(), true);
        assertEquals(105.0, enemy.getHealth());
        CombatSystem.attack(player, enemy, new AttackHeavy(), false); // miss — no change
        assertEquals(105.0, enemy.getHealth());

        // Critical attack: damage = (20.0+30.0)*1.0 - 20.0 = 30.0 → health 105 - 30 = 75
        CombatSystem.attack(player, enemy, new AttackCritical(), true);
        assertEquals(75.0, enemy.getHealth());
        CombatSystem.attack(player, enemy, new AttackCritical(), false); // miss — no change
        assertEquals(75.0, enemy.getHealth());
    }

    @Test
    void defendTest() {
        Player player = new Player("John Doe", new AffEARTHGROWLER());

        // Evade: no defense bonus, no mana cost, sets tempDodge = true
        CombatSystem.defend(player, new DefendEvade(), true);
        assertEquals(0.0, player.getTempDefense());
        assertEquals(20.0, player.getMagicPower());
        assertTrue(player.getTempDodge());

        player.setTempDodge(false);

        // Harden: +20 tempDefense, costs 5 mana → magic 20 - 5 = 15
        CombatSystem.defend(player, new DefendHarden(), false);
        assertEquals(20.0, player.getTempDefense());
        assertEquals(15.0, player.getMagicPower());
        assertFalse(player.getTempDodge());

        // Guard: +10 tempDefense, no mana cost
        CombatSystem.defend(player, new DefendGuard(), false);
        assertEquals(10.0, player.getTempDefense());
        assertEquals(15.0, player.getMagicPower());
        assertFalse(player.getTempDodge());
    }

    @Test
    void evadeTest() {
        Player player = new Player("John Doe", new AffEARTHGROWLER());
        Enemy enemy = new Enemy("Goblin", new AffEARTHGROWLER());
        player.setTempDodge(true);
        // A sure-hit attack should be blocked by the dodge flag
        CombatSystem.attack(enemy, player, new AttackHeavy(), true);
        assertEquals(130.0, player.getHealth());
    }

    @Test
    void abilityTest() {
        Player player = new Player("John Doe", new AffEARTHGROWLER());

        // Attack boost: +15 attack, -5 mana
        CombatSystem.ability(player, new AbilityAttack());
        assertEquals(35.0, player.getAttackPower());
        assertEquals(15.0, player.getMagicPower());

        player.setMagicPower(20.0);

        // Health restore: +20 health, -5 mana
        CombatSystem.ability(player, new AbilityHealth());
        assertEquals(150.0, player.getHealth());
        assertEquals(15.0, player.getMagicPower());

        player.setMagicPower(20.0);

        // Elusion boost: +10 elusion, -10 mana
        CombatSystem.ability(player, new AbilityElusion());
        assertEquals(30.0, player.getElusion());
        assertEquals(10.0, player.getMagicPower());
    }
}
