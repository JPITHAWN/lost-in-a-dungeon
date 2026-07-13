import javax.swing.JFrame;

// Main application window. Wraps GuiGamePanel in a JFrame and starts the game.
public class GuiFrame extends JFrame {
    GamePanel panel = new GamePanel();

    public GuiFrame() {}

    public void initialise() {
        setTitle("Lost in a Dungeon");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(panel);
        panel.printToConsole("Welcome to Lost in A Dungeon.");
        panel.printToConsole("Press [ENTER] to start game.");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
