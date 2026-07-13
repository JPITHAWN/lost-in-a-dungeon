import java.util.HashMap;
import javax.swing.JTextArea;

// Dungeon map stored as a sparse grid: position string -> entity.
// Empty tiles are simply absent from the map. Built by dungeonBuilder.
public class Dungeon {
    // Maps "XY" position strings to the entity occupying that tile
    public HashMap<String, DungeonEntity> dunEntities = new HashMap<>();
    private int mapSize;

    public Dungeon(int mapSize, HashMap<String, DungeonEntity> dungeonGrid) {
        this.mapSize = mapSize;
        this.dunEntities = dungeonGrid;
    }

    public boolean checkTile(String xy) {
        return dunEntities.containsKey(xy);
    }

    // Moves the player from oldPos to newPos, applying tile effects.
    // Key tiles are collected automatically; exit requires 3 keys.
    public void playerMove(String oldPos, String newPos, Player player) {
        if (!dunEntities.containsKey(newPos)) {
            updatePlayerPosinDungeon(oldPos, newPos, player);
        } else {
            if (dunEntities.get(newPos) instanceof Keys) {
                player.setObtainedKeys(player.getObtainedKeys() + 1);
                updatePlayerPosinDungeon(oldPos, newPos, player);
            } else if (dunEntities.get(newPos) instanceof Exit) {
                if (player.getObtainedKeys() >= 3) {
                    player.setCompletionStatus(true);
                    updatePlayerPosinDungeon(oldPos, newPos, player);
                }
            }
        }
    }

    // Removes player from old tile, places on new tile, updates player's position field
    public void updatePlayerPosinDungeon(String oldPos, String newPos, Player player) {
        dunEntities.remove(oldPos);
        dunEntities.put(newPos, player);
        player.setCurrentPos(newPos);
    }

    // Position strings are "XY" format: first char = X axis, second char = Y axis
    public int getposX(String pos) { return Integer.parseInt(pos.substring(0, 1)); }
    public int getposY(String pos) { return Integer.parseInt(pos.substring(1, 2)); }

    // Renders a character map of the dungeon: @ = player, o = key, X = exit, . = empty
    public void printMap(JTextArea console) {
        char[][] mapGrid = new char[mapSize][mapSize];
        for (int i = 0; i < mapSize; i++) {
            java.util.Arrays.fill(mapGrid[i], '.');
        }
        console.append("@ : Player\n");
        console.append("o : Keys\n");
        console.append("X : Exit Portal\n");

        dunEntities.forEach((key, value) -> {
            mapGrid[getposY(key)][getposX(key)] = value.getSymbol();
        });
        for (int y = 0; y < mapSize; y++) {
            for (int x = 0; x < mapSize; x++) {
                console.append(mapGrid[y][x] + " ");
            }
            console.append("\n");
        }
    }
}
