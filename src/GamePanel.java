import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.*;

/**
 * Main game panel: dark fantasy-themed console display and text input.
 * Sends player input to Game, then triggers the next state's display phase.
 *
 * Border-fix: a transparent inner wrapper with EmptyBorder insets isolates
 * the outer gold LineBorder from JScrollPane's viewport repaints, preventing
 * the top border from being overwritten when the console fills with text.
 */
public class GamePanel extends JPanel {

    // ── UI components ────────────────────────────────────────────────────────
    JTextArea console;
    private JTextField inputField;
    private JButton    enterButton;

    // ── Colour palette ───────────────────────────────────────────────────────
    private static final Color BG_VOID      = new Color(6,  6,  10);
    private static final Color BG_PANEL     = new Color(0,  0,  0);
    private static final Color BG_INPUT     = new Color(0,  0,  0);
    private static final Color GOLD         = new Color(212, 175, 55);
    private static final Color GOLD_DIM     = new Color(140, 110, 30);
    private static final Color GOLD_BRIGHT  = new Color(255, 220, 90);
    private static final Color TEXT_COLOR   = new Color(245, 240, 220);
    private static final Color SCROLLTHUMB  = new Color(120,  90, 22);

    private static Game game;

    // ════════════════════════════════════════════════════════════════════════
    public GamePanel() {
        game = new Game();

        setLayout(new BorderLayout());
        setBackground(BG_VOID);

        // ── Outer gold border  ── the KEY fix is the inner EmptyBorder wrapper
        // below, which keeps child components from ever painting over this border.
        setBorder(BorderFactory.createCompoundBorder(
            new ShadowBorder(GOLD, GOLD_DIM, 2),          // outer glow line
            BorderFactory.createLineBorder(BG_VOID, 4)    // gap  ← prevents overpainting
        ));

        // ── Title bar ────────────────────────────────────────────────────────
        add(buildTitlePanel(), BorderLayout.NORTH);

        // ── Centre: console ──────────────────────────────────────────────────
        add(buildTopPanel(),   BorderLayout.CENTER);

        // ── Bottom: input + button ───────────────────────────────────────────
        add(buildBottomPanel(), BorderLayout.SOUTH);
    }

    //Section builders
    private JPanel buildTitlePanel() {
        // Gradient background panel
        JPanel titlePanel = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Rich dark-amber gradient
                GradientPaint grad = new GradientPaint(
                    0, 0,          new Color(22, 16, 4),
                    getWidth(), 0, new Color(10,  8, 2));
                g2.setPaint(grad);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Decorative bottom separator with a thin bright line
                g2.setColor(GOLD_DIM);
                g2.fillRect(0, getHeight() - 2, getWidth(), 2);
                g2.setColor(GOLD_BRIGHT);
                g2.fillRect(0, getHeight() - 1, getWidth(), 1);
                g2.dispose();
            }
        };
        titlePanel.setOpaque(false);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // Decorative rune / separator labels on each side
        JLabel leftRune  = runeLabel("⸸ ✦ ⸸");
        JLabel rightRune = runeLabel("⸸ ✦ ⸸");

        JLabel title = new JLabel("Lost in a Dungeon", SwingConstants.CENTER);
        title.setOpaque(false);
        title.setForeground(GOLD_BRIGHT);
        title.setFont(loadSerifBold(24));
        title.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        titlePanel.add(leftRune,  BorderLayout.WEST);
        titlePanel.add(title,     BorderLayout.CENTER);
        titlePanel.add(rightRune, BorderLayout.EAST);
        return titlePanel;
    }

    private JPanel buildTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout(6, 0));
        topPanel.setBackground(BG_VOID);
        topPanel.setBorder(BorderFactory.createEmptyBorder(6, 6, 3, 6));

        // ── Console ──────────────────────────────────────────────────────────
        console = new JTextArea();
        console.setEditable(false);
        console.setBackground(BG_PANEL);
        console.setForeground(TEXT_COLOR);
        console.setFont(new Font("Consolas", Font.PLAIN, 14));
        console.setLineWrap(true);
        console.setWrapStyleWord(true);
        console.setSelectionColor(new Color(80, 60, 10));
        console.setSelectedTextColor(GOLD_BRIGHT);
        console.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

        JScrollPane scrollPane = new JScrollPane(console);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD_DIM, 1),
            BorderFactory.createLineBorder(BG_VOID,   1)   // inner shadow
        ));
        scrollPane.setBackground(BG_PANEL);
        scrollPane.getViewport().setBackground(BG_PANEL);
        styleScrollBar(scrollPane.getVerticalScrollBar());
        styleScrollBar(scrollPane.getHorizontalScrollBar());

        topPanel.add(scrollPane, BorderLayout.CENTER);
        return topPanel;
    }

    private JPanel buildBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 10)) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(10, 8, 4));
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Top separator
                g2.setColor(GOLD_DIM);
                g2.fillRect(0, 0, getWidth(), 2);
                g2.setColor(new Color(80, 60, 15));
                g2.fillRect(0, 1, getWidth(), 1);
                g2.dispose();
            }
        };
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // ── Input field ───────────────────────────────────────────────────────
        inputField = new JTextField(22);
        inputField.setBackground(BG_INPUT);
        inputField.setForeground(Color.WHITE);
        inputField.setCaretColor(GOLD);
        inputField.setFont(new Font("Consolas", Font.PLAIN, 14));
        inputField.setSelectionColor(new Color(100, 78, 18));
        inputField.setSelectedTextColor(GOLD_BRIGHT);
        inputField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD_DIM,         1),
            BorderFactory.createEmptyBorder(7, 12, 7, 12)
        ));

        // Focus glow effect
        inputField.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                inputField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(GOLD, 1),
                    BorderFactory.createEmptyBorder(7, 12, 7, 12)));
            }
            @Override public void focusLost(FocusEvent e) {
                inputField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(GOLD_DIM, 1),
                    BorderFactory.createEmptyBorder(7, 12, 7, 12)));
            }
        });

        // ── ENTER button ──────────────────────────────────────────────────────
        enterButton = new JButton("ENTER") {
            private boolean hovered  = false;
            private boolean pressed  = false;
            {
                addMouseListener(new MouseAdapter() {
                    @Override public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                    @Override public void mouseExited (MouseEvent e) { hovered = false; repaint(); }
                    @Override public void mousePressed(MouseEvent e) { pressed = true;  repaint(); }
                    @Override public void mouseReleased(MouseEvent e){ pressed = false; repaint(); }
                });
            }
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color base = pressed  ? new Color(70, 55, 10)
                           : hovered  ? new Color(45, 35,  8)
                           :            new Color(28, 20,  4);
                GradientPaint gp = new GradientPaint(0, 0, base.brighter(),
                                                     0, getHeight(), base);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 4, 4);
                // Shine line on top
                g2.setColor(new Color(255, 200, 80, 40));
                g2.fillRect(0, 0, getWidth(), 1);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        enterButton.setForeground(GOLD_BRIGHT);
        enterButton.setBackground(new Color(28, 20, 4));
        enterButton.setFocusPainted(false);
        enterButton.setContentAreaFilled(false);
        enterButton.setFont(new Font("Arial", Font.BOLD, 12));
        enterButton.setPreferredSize(new Dimension(96, 36));
        enterButton.setBorder(BorderFactory.createLineBorder(GOLD_DIM, 1));
        enterButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        bottomPanel.add(inputField);
        bottomPanel.add(enterButton);

        enterButton.addActionListener(e -> sendInput());
        inputField.addActionListener(e -> sendInput());
        return bottomPanel;
    }

    //Helpers

    /** Styles a JScrollBar with gold thumb and invisible track arrow buttons. */
    private void styleScrollBar(JScrollBar bar) {
        bar.setBackground(BG_PANEL);
        bar.setUI(new BasicScrollBarUI() {
            @Override protected void configureScrollBarColors() {
                thumbColor         = SCROLLTHUMB;
                thumbDarkShadowColor = GOLD_DIM;
                trackColor         = new Color(14, 14, 20);
            }
            @Override protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(r.x, r.y, SCROLLTHUMB.brighter(),
                                                     r.x + r.width, r.y, SCROLLTHUMB);
                g2.setPaint(gp);
                g2.fillRoundRect(r.x + 2, r.y + 2, r.width - 4, r.height - 4, 4, 4);
                g2.setColor(GOLD_DIM);
                g2.drawRoundRect(r.x + 2, r.y + 2, r.width - 5, r.height - 5, 4, 4);
                g2.dispose();
            }
            @Override protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
                g.setColor(new Color(14, 14, 20));
                g.fillRect(r.x, r.y, r.width, r.height);
            }
            @Override protected JButton createDecreaseButton(int o) { return zeroBtn(); }
            @Override protected JButton createIncreaseButton(int o) { return zeroBtn(); }
            private JButton zeroBtn() {
                JButton b = new JButton();
                b.setPreferredSize(new Dimension(0, 0));
                b.setMinimumSize(new Dimension(0, 0));
                b.setMaximumSize(new Dimension(0, 0));
                return b;
            }
        });
    }

    private JLabel runeLabel(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setOpaque(false);
        l.setForeground(GOLD_DIM);
        l.setFont(new Font("Serif", Font.PLAIN, 14));
        l.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 16));
        return l;
    }

    private Font loadSerifBold(int size) {
        return new Font("Palatino Linotype", Font.BOLD, size);
    }


    //Game I/O

    private void sendInput() {
        String input = inputField.getText().trim();
        inputField.setText("");
        game.processCommand(input, console, true);
        game.processCommand("",    console, false);
        console.setCaretPosition(console.getDocument().getLength());
    }

    public void printToConsole(String text) {
        console.append(text + "\n");
    }



    //Inner class border

    /** A LineBorder that paints a bright outer edge and a dimmer inner edge,
     *  giving the illusion of a thin glow without relying on BevelBorder. */
    private static class ShadowBorder extends AbstractBorder {
        private final Color bright, dim;
        private final int thickness;
        ShadowBorder(Color bright, Color dim, int thickness) {
            this.bright = bright; this.dim = dim; this.thickness = thickness;
        }
        @Override public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            // outer bright line
            g2.setColor(bright);
            g2.setStroke(new BasicStroke(1));
            g2.drawRect(x, y, w - 1, h - 1);
            // inner dim line
            g2.setColor(dim);
            g2.drawRect(x + 1, y + 1, w - 3, h - 3);
            g2.dispose();
        }
        @Override public Insets getBorderInsets(Component c) {
            return new Insets(thickness, thickness, thickness, thickness);
        }
        @Override public Insets getBorderInsets(Component c, Insets i) {
            i.set(thickness, thickness, thickness, thickness); return i;
        }
    }
}