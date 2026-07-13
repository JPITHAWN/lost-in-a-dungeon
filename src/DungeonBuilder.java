import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ThreadLocalRandom;

// Design Pattern: Builder
// Assembles a Dungeon step by step:
//   1. setDungeonMap()          — initialise the coordinate pool
//   2. generatePlayerLocation() — place the player
//   3. initializeDungeon()      — place keys and exit, return the finished Dungeon
public class DungeonBuilder {
    private ArrayList<String> mapCoords = new ArrayList<>();  // available positions
    private int mapSize;
    private HashMap<String, DungeonEntity> dungeonGrid = new HashMap<>();

    public DungeonBuilder() {}

    // Fills mapCoords with "XY" position strings for a mapSize × mapSize grid
    public DungeonBuilder setDungeonMap(int mapSize) {
        this.mapSize = mapSize;
        for (int y = 0; y < mapSize; y++) {
            for (int x = 0; x < mapSize; x++) {
                mapCoords.add(Integer.toString(x) + Integer.toString(y));
            }
        }
        return this;
    }

    // Places an entity at the given pool index and removes that position from the pool
    private void generateEntityLocations(int gridLoc, DungeonEntity ent) {
        dungeonGrid.put(mapCoords.get(gridLoc), ent);
        mapCoords.remove(gridLoc);
    }

    // Places the player, records their starting position, and configures their map size
    public DungeonBuilder generatePlayerLocation(int gridLoc, Player player) {
        String playerPos = mapCoords.get(gridLoc);
        player.setCurrentPos(playerPos);
        player.setMapSize(mapSize);
        dungeonGrid.put(mapCoords.get(gridLoc), player);
        mapCoords.remove(gridLoc);
        return this;
    }

    // Returns a random index into the remaining coordinate pool
    public int setRandomCoords() {
        return ThreadLocalRandom.current().nextInt(mapCoords.size());
    }

    // Places 3 keys and 1 exit at random positions, then returns the finished Dungeon
    public Dungeon initializeDungeon() {
        generateEntityLocations(setRandomCoords(), new Keys());
        generateEntityLocations(setRandomCoords(), new Keys());
        generateEntityLocations(setRandomCoords(), new Keys());
        generateEntityLocations(setRandomCoords(), new Exit());
        return new Dungeon(mapSize, dungeonGrid);
    }
}
