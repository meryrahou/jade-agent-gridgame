import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameGUI extends JFrame {

    private JPanel[][] cells;
    private JPanel gridPanel;
    private JPanel dashboardPanel;

    private static final int CELL_SIZE = 100;
    private static final Map<String, Color> COLOR_MAP = Map.of(
        "Red", Color.RED,
        "Blue", Color.BLUE,
        "Green", Color.GREEN,
        "Yellow", Color.YELLOW
    );

    private Map<String, JLabel> playerTokenLabels = new HashMap<>();
    private Map<String, Point> playerGoals = new HashMap<>();
    private Map<String, Point> playerPositions = new HashMap<>();

    public GameGUI(Case[][] grid) {
        setTitle("Colored Trails Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Grid panel
        gridPanel = new JPanel(new GridLayout(grid.length, grid[0].length));
        cells = new JPanel[grid.length][grid[0].length];

        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid[0].length; x++) {
                JPanel panel = new JPanel();
                panel.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                panel.setBackground(COLOR_MAP.getOrDefault(grid[y][x].getColor(), Color.LIGHT_GRAY));
                panel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                gridPanel.add(panel);
                cells[y][x] = panel;
            }
        }

        add(gridPanel, BorderLayout.CENTER);

        // Dashboard panel
        dashboardPanel = new JPanel();
        dashboardPanel.setLayout(new BoxLayout(dashboardPanel, BoxLayout.Y_AXIS));
        dashboardPanel.setPreferredSize(new Dimension(200, CELL_SIZE * grid.length));
        dashboardPanel.setBorder(BorderFactory.createTitledBorder("Player Info"));

        // Add dashboard info for two players
        for (int i = 1; i <= 2; i++) {
            String playerName = "Player" + i;
            JLabel playerLabel = new JLabel(playerName + " Tokens:");
            JLabel tokensLabel = new JLabel("Loading...");
            playerTokenLabels.put(playerName, tokensLabel);

            dashboardPanel.add(playerLabel);
            dashboardPanel.add(tokensLabel);
            dashboardPanel.add(Box.createRigidArea(new Dimension(0, 15))); // spacing
        }

        add(dashboardPanel, BorderLayout.EAST);

        pack();
        setVisible(true);
    }

    // Clears labels from all cells (to reset overlays)
    private void resetOverlay() {
        for (int y = 0; y < cells.length; y++) {
            for (int x = 0; x < cells[0].length; x++) {
                cells[y][x].removeAll();
                cells[y][x].setBorder(BorderFactory.createLineBorder(Color.BLACK));
                cells[y][x].repaint();
            }
        }
    }

    public void updatePlayerPosition(String playerName, int x, int y, int goalX, int goalY) {
        SwingUtilities.invokeLater(() -> {
            // Store positions
            playerPositions.put(playerName, new Point(x, y));
            playerGoals.put(playerName, new Point(goalX, goalY));

            resetOverlay();

            // Draw goal cells with magenta border and label
            for (Map.Entry<String, Point> entry : playerGoals.entrySet()) {
                Point goal = entry.getValue();
                JPanel cell = cells[goal.y][goal.x];
                cell.setBorder(BorderFactory.createLineBorder(Color.MAGENTA, 3));

                JLabel goalLabel = new JLabel(entry.getKey() + " Goal");
                goalLabel.setFont(new Font("Arial", Font.BOLD, 10));
                goalLabel.setForeground(Color.MAGENTA);
                cell.add(goalLabel);
            }

            // Draw players on their cells
            for (Map.Entry<String, Point> entry : playerPositions.entrySet()) {
                String player = entry.getKey();
                Point pos = entry.getValue();

                JPanel cell = cells[pos.y][pos.x];
                cell.setBackground(Color.DARK_GRAY); // for example, highlight player cell

                JLabel playerLabel = new JLabel(player);
                playerLabel.setFont(new Font("Arial", Font.BOLD, 12));
                playerLabel.setForeground(Color.WHITE);
                cell.add(playerLabel);
            }

            repaint();
        });
    }

    public void updatePlayerTokens(String playerName, List<String> tokens) {
        SwingUtilities.invokeLater(() -> {
            JLabel label = playerTokenLabels.get(playerName);
            if (label != null) {
                label.setText(String.join(", ", tokens));
            }
        });
    }
}
