import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicButtonUI;

/**
 * Represents the game board GUI as a 3x3 grid of buttons
 * and handles button clicks to execute game moves
 */
public class Board extends JFrame {

    // constants
    private final CellButton[] cells = new CellButton[9];
    private final List<int[]> winningLines = new ArrayList<>();
    private final Color winningFill = Color.decode("#28533D");
    private final TicTacToe game;

    // rounded background for x's turn
    private final JLabel status = new JLabel("X's Turn", SwingConstants.CENTER) {
        @Override
        protected void paintComponent(Graphics graphics) {
            // Draw the rounded background before Swing draws X's Turn text
            paintRounded(graphics, this, getBackground(), border, 36);
            super.paintComponent(graphics);
        }
    };
    private final JLabel modeLabel = new JLabel("TWO PLAYERS", SwingConstants.CENTER);
    // changed the color and design for cells, labels, borders
    private final Color background = Color.decode("#080B16");
    private final Color surface = Color.decode("#171D2B");
    private final Color card = Color.decode("#252A38");
    private final Color gold = Color.decode("#D4AF37");
    private final Color goldHover = Color.decode("#E6C45A");
    private final Color border = Color.decode("#65552B");
    private final Color muted = Color.decode("#A7AAB5");
    private final Color xColor = Color.decode("#F5E6CA");
    private final Color oColor = gold;


    /**
     * Mark a position (cell) with a player (X or O)
     */
    public void setCell(int position, int player) {
        // TODO Task 1
            // The button index matches the position in the game board array.
            CellButton cell = cells[position];

            if (player == TicTacToe.PLAYER_X) {
                cell.setLabel("X"); // display x
                cell.setForeground(xColor);
            } else if (player == TicTacToe.PLAYER_O) {
                cell.setLabel("O"); // display O
                cell.setForeground(oColor);
            }
    }

    /******************************************************/
    /***** No changes necessary from this point onward ****/
    /******************************************************/

    /** Constructor */
    public Board(TicTacToe game) {
        super("Tic Tac Toe");
        this.game = game;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel root = new JPanel(new BorderLayout(0, 14));// dark background
        root.setBackground(background);
        root.setBorder(new EmptyBorder(22, 28, 22, 28));
        setContentPane(root);

        JPanel header = new JPanel(new GridLayout(3, 1, 0, 5)); // // Stack the header elements vertically
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        JLabel heading = new JLabel("TIC TAC TOE", SwingConstants.CENTER);
        heading.setForeground(gold);
        heading.setFont(new Font("Montserrat", Font.BOLD, 32));// used large bold title
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        modeLabel.setForeground(muted); // smaller, muted label for the game mode.
        modeLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        modeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        status.setForeground(xColor);
        status.setBackground(card);
        status.setFont(new Font("Segoe UI", Font.BOLD, 17));
        status.setPreferredSize(new Dimension(224, 36));
        JPanel turnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0)); // center the turn level size
        turnRow.setOpaque(false);
        turnRow.add(status);

        header.add(heading);
        header.add(Box.createVerticalStrut(4));
        header.add(Box.createVerticalStrut(10));
        header.add(turnRow);
        header.add(Box.createVerticalStrut(6));
        header.add(modeLabel);
        root.add(header, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 3, 10, 10)) { // nine cells in 3-3 grid
            @Override
            protected void paintChildren(Graphics graphics) {
                super.paintChildren(graphics);
                // Draw the line last so the buttons do not cover it.
                drawWinningLines(graphics);
            }

            @Override
            protected boolean isPaintingOrigin() {
                return true;  // Redraw the line when a button repaints.
            }
        };
        grid.setOpaque(false);
        Font markFont = new Font("Montserrat", Font.BOLD, 60);
        for (int i = 0; i < cells.length; i++) {
            // Remember this button's square so a later click plays in the right place.
            final int position = i;
            CellButton cell = new CellButton();
            styleButton(cell, card, border, 20); // all cells rounded corner
            cell.setForeground(xColor);
            cell.setBackground(surface);
            cell.setBorder(new EmptyBorder(0, 0, 0, 0));
            cell.addActionListener(e -> game.makeMove(position));
            cells[i] = cell;
            grid.add(cell);
        }


        // controls and connect each button to its action
        JPanel controls = new JPanel(new GridLayout(2, 2, 10, 10));
        controls.setOpaque(false);
        JButton restart = control("New game");
        restart.addActionListener(e -> game.newGame());
        JButton mode = control("Switch mode");
        mode.addActionListener(e -> game.toggleComputer());
        JButton save = control("Save game");
        save.addActionListener(e -> chooseFile(false));
        JButton load = control("Load game");
        load.addActionListener(e -> chooseFile(true));
        // display New Game and Switch mode
        controls.add(restart);
        controls.add(mode);
        controls.add(save); // for save
        controls.add(load); // for load

        // Set the grid and controls manually so the board can stay square
        JPanel playArea = new JPanel(null){
            @Override
            public void doLayout() {
                int controlsHeight = controls.getPreferredSize().height;
                int gap = 12;
                // Use the available width and height to keep the board square.
                int boardHeight = getHeight() - controlsHeight - gap;
                int side = Math.max(0, Math.min(500, Math.min(getWidth(), boardHeight)));
                // Make the space left after the two gaps divisible by three.
                if (side >= 2 * 10) {
                    side -= (side - 2 * 10) % 3;
                }
                int top = Math.max(0, (boardHeight - side) / 2);
                int controlsWidth = Math.min(getWidth(), Math.max(side, 224));
                grid.setBounds((getWidth() - side) / 2, top, side, side);
                controls.setBounds((getWidth() - controlsWidth) / 2, top + side + gap,
                        controlsWidth, controlsHeight);

                // Reduce the mark font size as the cells get smaller.
                int cellSide = (side - 2 * 10) / 3;
                int markSize = Math.max(14, Math.min(markFont.getSize(), cellSide * 3 / 4));
                if (cells[0].getFont().getSize() != markSize) {
                    Font fittedFont = markFont.deriveFont((float) markSize);
                    for (CellButton cell : cells) {
                        cell.setFont(fittedFont);
                    }
                }
            }
        };

        playArea.setOpaque(false);
        playArea.add(grid);
        playArea.add(controls);
        root.add(playArea, BorderLayout.CENTER);

        Rectangle screen = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        setMinimumSize(new Dimension(Math.min(380, screen.width), Math.min(580, screen.height)));
        setSize(Math.min(620, screen.width), Math.min(790, screen.height));
        setLocationRelativeTo(null);
    }


    /** Set up the control buttons */
    private JButton control(String title) {
        JButton button = new JButton(title);
        boolean primary = "New game".equals(title);
        styleButton(button, primary ? goldHover : card, primary ? gold : border, 18);
        button.setFont(font("Segoe UI", Font.BOLD, 16));
        button.setForeground(primary ? background : gold);
        button.setBackground(primary ? gold : background);
        button.setBorder(new EmptyBorder(11, 14, 11, 14));
        return button;
    }

    /** Paint rounded buttons while Swing handles their text and clicks. */
    private void styleButton(JButton button, Color hoverFill, Color outline, int arc) {
        button.setUI(new BasicButtonUI() {
            @Override
            public void paint(Graphics graphics, JComponent component) {
                boolean hovered = button.isEnabled()
                        && button.isRolloverEnabled()
                        && button.getModel().isRollover();
                Color fill = hovered ? hoverFill : button.getBackground();
                Color stroke = hovered ? goldHover : outline;
                if (button.isFocusOwner()) {
                    stroke = button.getForeground();
                }
                paintRounded(graphics, component, fill, stroke, arc);
                super.paint(graphics, component);
            }
        });
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setRolloverEnabled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private static void paintRounded(Graphics graphics, JComponent component,
                                     Color fill, Color outline, int arc) {
        Graphics2D painter = (Graphics2D) graphics.create();
        painter.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        painter.setColor(fill);
        painter.fillRoundRect(1, 1, component.getWidth() - 2, component.getHeight() - 2, arc, arc);
        painter.setColor(outline);
        painter.drawRoundRect(1, 1, component.getWidth() - 3, component.getHeight() - 3, arc, arc);
        painter.dispose();
    }

    private static Font font(String family, int style, int size) {
        for (String name : new String[]{family, "Segoe UI", "Arial", "Liberation Sans"}) {
            Font candidate = new Font(name, style, size);
            if (!Font.DIALOG.equals(candidate.getFamily())) {
                return candidate;
            }
        }
        return new Font(Font.SANS_SERIF, style, size);
    }

    private void drawWinningLines(Graphics graphics) {
        if (winningLines.isEmpty()) {
            return;
        }

        Graphics2D pen = (Graphics2D) graphics.create();
        pen.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        for (int[] line : winningLines) {
            CellButton first = cells[line[0]];
            CellButton last = cells[line[2]];

            // Use the button centers so the line passes through the marks at any window size.
            int startX = first.getX() + first.getWidth() / 2;
            int startY = first.getY() + first.getHeight() / 2;
            int endX = last.getX() + last.getWidth() / 2;
            int endY = last.getY() + last.getHeight() / 2;

            float width = Math.max(3f, first.getWidth() / 22f);
            pen.setStroke(new BasicStroke(width, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            pen.setColor(first.getForeground());
            pen.drawLine(startX, startY, endX, endY);
        }

        pen.dispose();
    }


    /** Update the visible game status without changing the model */
    public void showStatus(String message, boolean computerEnabled) {
        status.setText(message);
        modeLabel.setText(computerEnabled ? "VS COMPUTER" : "TWO PLAYERS");
    }

    /** choose a file to be loaded */
    private void chooseFile(boolean loading) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File("game.txt"));
        int answer = loading ? chooser.showOpenDialog(this) : chooser.showSaveDialog(this);
        if (answer != JFileChooser.APPROVE_OPTION) return;
        try {
            String path = chooser.getSelectedFile().getPath();
            if (loading) game.loadGame(path); else game.saveGame(path);
        } catch (java.io.IOException ex) {
            System.out.println("File operation failed: " + ex.getMessage());
        }
    }

    public void highlightLine(int[] line) {
        // One move can complete two lines. Keep each one so both are drawn.
        winningLines.add(line);

        for (int position : line) {
            CellButton cell = cells[position];
            cell.setBackground(winningFill);
            cell.setRolloverEnabled(false);
            cell.getModel().setRollover(false);
        }

        repaint();
    }

    // Clear the board and remove the winning lines.
    public void clear() {
        winningLines.clear();

        for (CellButton cell : cells) {
            cell.setText("");
            cell.setBackground(surface);
            cell.setRolloverEnabled(true);
        }

        repaint();
    }

    /** just a small adapter */
    private static final long serialVersionUID = 1L;
    private static class CellButton extends JButton {
        private static final long serialVersionUID = 1L;
        CellButton() { super(""); }
        public void setLabel(String label) { setText(label); }
    }
}
