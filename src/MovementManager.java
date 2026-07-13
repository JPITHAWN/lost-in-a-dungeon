import javax.swing.JTextArea;

// Handles movement commands in the dungeon, enforcing boundary checks.
public class MovementManager {

    public MovementManager() {}

    // Moves the player one tile in the given direction and returns the next state.
    // Returns state_InGameMenu for "B" (back), otherwise state_Explore.
    public GameStateInterface moveInDungeon(Player player, Dungeon dungeon, String moveChoice, JTextArea console) {
        String currentPos = player.getCurrentPos();
        int currentX = Integer.parseInt(currentPos.substring(0, 1));
        int currentY = Integer.parseInt(currentPos.substring(1, 2));
        switch (moveChoice) {
            case "W" -> {
                if (currentY - 1 >= 0) {
                    dungeon.playerMove(player.getCurrentPos(), player.moveUp(player.getCurrentPos()), player);
                } else {
                    console.append("Cannot move Up!\n");
                }
                return new StateExplore();
            }
            case "S" -> {
                if (currentY + 1 < player.getMapSize()) {
                    dungeon.playerMove(player.getCurrentPos(), player.moveDown(player.getCurrentPos()), player);
                } else {
                    console.append("Cannot move Down!\n");
                }
                return new StateExplore();
            }
            case "A" -> {
                if (currentX - 1 >= 0) {
                    dungeon.playerMove(player.getCurrentPos(), player.moveLeft(player.getCurrentPos()), player);
                } else {
                    console.append("Cannot move Left!\n");
                }
                return new StateExplore();
            }
            case "D" -> {
                if (currentX + 1 < player.getMapSize()) {
                    dungeon.playerMove(player.getCurrentPos(), player.moveRight(player.getCurrentPos()), player);
                } else {
                    console.append("Cannot move Right!\n");
                }
                return new StateExplore();
            }
            case "B" -> {
                return new StateInGameMenu();
            }
            default -> {
                console.append(GamePrint.invalidGUIInputError());
                return new StateExplore();
            }
        }
    }
}
