// Player-controlled character.
// Extends Character with dungeon navigation state and movement methods.
// Implements dungeonEntity so the player can be stored in the dungeon grid.
public class Player extends Character implements DungeonEntity {
    private String currentPos = null;  // two-char "XY" position string
    private boolean isAlive;
    private boolean hasExited;         // true once player reaches exit with 3 keys
    private int mapSize;
    private int obtainedKeys;          // must reach 3 to unlock the exit

    public Player(String name, Character affinityType) {
        super(affinityType.getAffinity(), affinityType.getAttackPower(), affinityType.getMagicPower(),
                affinityType.getHealth(), affinityType.getDefense(), affinityType.getElusion());
        setName(name);
        setType("Player");
        isAlive = true;
        obtainedKeys = 0;
        hasExited = false;
    }

    @Override
    public char getSymbol() {
        return '@';
    }

    // Getters
    public String getCurrentPos() { return currentPos; }
    public boolean getAliveStatus() { return isAlive; }
    public boolean getCompletionStatus() { return hasExited; }
    public int getObtainedKeys() { return obtainedKeys; }
    public int getMapSize() { return mapSize; }

    // Setters
    public void setCurrentPos(String currentPos) { this.currentPos = currentPos; }
    public void setAliveStatus(boolean isAlive) { this.isAlive = isAlive; }
    public void setCompletionStatus(boolean hasExited) { this.hasExited = hasExited; }
    public void setObtainedKeys(int obtainedKeys) { this.obtainedKeys = obtainedKeys; }
    public void setMapSize(int mapSize) { this.mapSize = mapSize; }

    // Movement methods: return new position string.
    // Boundary checks are performed by movementManager before these are called.
    // Position format: first char = X, second char = Y.

    public String moveUp(String currentPos) {
        String x = currentPos.substring(0, 1);
        int y = Integer.parseInt(currentPos.substring(1, 2)) - 1;
        return x + Integer.toString(y);
    }

    public String moveDown(String currentPos) {
        String x = currentPos.substring(0, 1);
        int y = Integer.parseInt(currentPos.substring(1, 2)) + 1;
        return x + Integer.toString(y);
    }

    public String moveLeft(String currentPos) {
        String y = currentPos.substring(1, 2);
        int x = Integer.parseInt(currentPos.substring(0, 1)) - 1;
        return Integer.toString(x) + y;
    }

    public String moveRight(String currentPos) {
        String y = currentPos.substring(1, 2);
        int x = Integer.parseInt(currentPos.substring(0, 1)) + 1;
        return Integer.toString(x) + y;
    }
}
