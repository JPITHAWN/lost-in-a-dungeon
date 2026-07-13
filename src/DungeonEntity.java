// Marker interface for anything that occupies a dungeon tile.
// Implemented by Player, Keys, and Exit.
public interface DungeonEntity {
    char getSymbol(); // single character shown on the map
}
