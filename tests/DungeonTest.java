import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DungeonTest {

    @Test
    void hasdungeonBeenBuiltCorrectly() {
        DungeonBuilder dungeonCreator = new DungeonBuilder();
        Player player = new Player("John Doe", new AffEARTHGROWLER());
        Dungeon dungeon = dungeonCreator
                .setDungeonMap(5)
                .generatePlayerLocation(0, player)
                .initializeDungeon();

        // Grid index 0 maps to position "00"
        assertEquals("00", player.getCurrentPos());
        // Player entity must exist in the dungeon map at their position
        assertTrue(dungeon.dunEntities.containsKey(player.getCurrentPos()));
        assertEquals(player, dungeon.dunEntities.get(player.getCurrentPos()));
    }
}
