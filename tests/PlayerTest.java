import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    @Test
    void playerHasCorrectName() {
        Player player = new Player("John Doe", new AffEARTHGROWLER());
        assertEquals("John Doe", player.getName());
    }

    @Test
    void playerHasCorrectAffinity() {
        Player player1 = new Player("John Doe", new AffEARTHGROWLER());
        assertEquals(AffinityLogic.EARTHGROWLER, player1.getAffinity());

        Player player2 = new Player("John Doe", new AffBLAZEKIN());
        assertEquals(AffinityLogic.BLAZEKIN, player2.getAffinity());

        Player player3 = new Player("John Doe", new AffSKYDWELLER());
        assertNotEquals(AffinityLogic.SHADOWLING, player3.getAffinity());
    }

    @Test
    void playerHasStats() {
        // EARTHGROWLER base stats: attack 20, magic 20, defense 20, elusion 20, health 130
        Player player = new Player("John Doe", new AffEARTHGROWLER());
        assertEquals(20.0, player.getAttackPower());
        assertEquals(20.0, player.getMagicPower());
        assertEquals(20.0, player.getDefense());
        assertEquals(20.0, player.getElusion());
        assertEquals(130.0, player.getHealth());
    }

    @Test
    void playerHasValidPosition() {
        Player player = new Player("John Doe", new AffEARTHGROWLER());
        DungeonBuilder dB = new DungeonBuilder();
        dB.setDungeonMap(5);
        dB.generatePlayerLocation(0, player);
        int x = Integer.parseInt(player.getCurrentPos().substring(0, 1));
        int y = Integer.parseInt(player.getCurrentPos().substring(1, 2));
        assertTrue(x >= 0);
        assertTrue(x <= 4);
        assertTrue(y >= 0);
        assertTrue(y <= 4);
    }

    @Test
    void playerCanMove() {
        Player player = new Player("John Doe", new AffEARTHGROWLER());
        player.setMapSize(5);
        player.setCurrentPos("22");
        assertEquals("21", player.moveUp(player.getCurrentPos()));
        assertEquals("23", player.moveDown(player.getCurrentPos()));
        assertEquals("12", player.moveLeft(player.getCurrentPos()));
        assertEquals("32", player.moveRight(player.getCurrentPos()));
    }

    @Test
    void playerisAlive() {
        Player player = new Player("John Doe", new AffEARTHGROWLER());
        assertTrue(player.getAliveStatus());
    }
}
