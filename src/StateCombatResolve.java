import java.util.Random;
import javax.swing.JTextArea;

// Design Pattern: State — executes one full combat turn (player action then enemy AI action).
// State transitions happen inside display() because resolution must be automatic
// (no additional player input is needed between player move and enemy move).
public class StateCombatResolve implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        // Player acts first
        CombatResult playerResult = CombatManager.move(context.playerMove, context.player, context.enemy);
        CombatPrint.printCombatResult(context.combatType, context.playerMove,
                context.player, context.enemy, console, playerResult);
        CombatSystem.clearTurnStats(context.enemy);

        // Enemy AI picks and executes a random move
        int move = new Random().nextInt(0, 8);
        String enemyMove = CombatManager.enemyAlgorithm(move);
        CombatResult enemyResult = CombatManager.move(enemyMove, context.enemy, context.player);
        CombatPrint.printCombatResult(CombatManager.getCombatType(move), enemyMove,
                context.enemy, context.player, console, enemyResult);
        CombatSystem.clearTurnStats(context.player);

        // Check win/loss conditions and transition to the appropriate next state
        if (context.player.getHealth() <= 0) {
            context.player.setAliveStatus(false);
            console.append("You died!\n");
            console.append("Exiting Game..Press any button to exit..\n");
            return new StateQuit();
        } else if (context.enemy.getHealth() <= 0) {
            console.append("Enemy defeated!\n");
            GamePrint.instructionsExplore(context.dungeon, console);
            return new StateExplore();
        } else {
            CombatPrint.instructionsCombat(console);
            return new StateCombatRoot();
        }
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        return this; // player input is not used during resolve phase
    }
}
