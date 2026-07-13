import javax.swing.JTextArea;

// Design Pattern: State — dungeon exploration; routes movement and triggers encounters
public class StateExplore implements GameStateInterface {
    @Override
    public GameStateInterface display(GameContext context, JTextArea console) {
        GamePrint.instructionsExplore(context.dungeon, console);
        return this;
    }

    @Override
    public GameStateInterface handleInput(String input, GameContext context, JTextArea console) {
        console.append(input + "\n");
        String oldPos = context.player.getCurrentPos();
        GameStateInterface nextState = context.moveMan.moveInDungeon(
                context.player, context.dungeon, input, console);
        String newPos = context.player.getCurrentPos();
        context.dungeon.printMap(console);

        if (context.player.getCompletionStatus()) {
            console.append("Player has completed the game!\n");
            return new StateQuit();
        } else if (!oldPos.equals(newPos)) {
            // Player moved to a new tile — trigger a random encounter
            nextState = context.encMan.randomEncounter(context.player, context.inv, console);
            if (nextState instanceof StateCombatRoot) {
                context.enemy = EnemyFactory.generateEnemy();
                console.append("An enemy has emerged from the shadows! Combat has begun..\n");
                context.enemy.printStats(console);
                context.player.printStats(console);
            }
            return nextState;
        }
        return nextState;
    }
}
