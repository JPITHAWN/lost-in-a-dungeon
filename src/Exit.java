// Exit portal. Stepping on this with 3 keys ends the game with a win.
public class Exit implements DungeonEntity {
    @Override
    public char getSymbol() {
        return 'X';
    }
}
