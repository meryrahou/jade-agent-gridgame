import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class GameGUI extends JFrame {

    private final Map<String, Point> playerGoals = new HashMap<>();
    private final Map<String, Point> playerPositions = new HashMap<>();
    private final Map<String, List<Point>> playerTrails = new HashMap<>();

    private static final int CELL_SIZE = 100;
    private static final Color[] COLORS = {
            Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW
    };
    private static final Map<String, Color> COLOR_MAP = new HashMap<>();

    static {
        COLOR_MAP.put("Red", Color.RED);
        COLOR_MAP.put("Blue", Color.BLUE);
        COLOR_MAP.put("Green", Color.GREEN);
        COLOR_MAP.put("Yellow", Color.YELLOW);
    }

    private JPanel[][] cells;

    public GameGUI(Case[][] grid) {
        setTitle("Colored Trails Game");
        setSize(CELL_SIZE * grid[0].length + 50, CELL_SIZE * grid.length + 50);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(grid.length, grid[0].length));

        cells = new JPanel[grid.length][grid[0].length];

        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid[0].length; x++) {
                JPanel panel = new JPanel();
                panel.setBackground(COLOR_MAP.getOrDefault(grid[y][x].getColor(), Color.LIGHT_GRAY));
                panel.setBorder(BorderFactory.createLineBorder(Color.black));
                panel.setLayout(new BorderLayout());
                add(panel);
                cells[y][x] = panel;
            }
        }

        setVisible(true);
    }

    public void updatePlayerPosition(String playerName, int x, int y, int goalX, int goalY) {
        SwingUtilities.invokeLater(() -> {
            resetOverlay();

            // Update player goal and position
            playerGoals.put(playerName, new Point(goalX, goalY));
            playerPositions.put(playerName, new Point(x, y));

            // Update player's trail list
            playerTrails.putIfAbsent(playerName, new ArrayList<>());
            List<Point> trail = playerTrails.get(playerName);

            // Add current position to trail if not already present
            Point currentPos = new Point(x, y);
            if (trail.isEmpty() || !trail.get(trail.size() - 1).equals(currentPos)) {
                trail.add(currentPos);
            }

            // Draw goals for all players
            for (Map.Entry<String, Point> entry : playerGoals.entrySet()) {
                Point goal = entry.getValue();
                JPanel goalCell = cells[goal.y][goal.x];
                goalCell.setBorder(BorderFactory.createLineBorder(Color.black, 3));

                JLabel goalLabel = new JLabel(entry.getKey() + "'s Goal");
                goalLabel.setFont(new Font("Arial", Font.BOLD, 10));
                goalLabel.setForeground(Color.BLACK);
                goalLabel.setHorizontalAlignment(SwingConstants.CENTER);
                goalLabel.setVerticalAlignment(SwingConstants.BOTTOM);
                goalCell.add(goalLabel, BorderLayout.SOUTH);
            }

            // Draw path dots for each player's trail
            for (Map.Entry<String, List<Point>> trailEntry : playerTrails.entrySet()) {
                Color trailColor = getTrailColor(trailEntry.getKey());
                for (Point pt : trailEntry.getValue()) {
                    JPanel cell = cells[pt.y][pt.x];
                    JLabel dotLabel = new JLabel("•");
                    dotLabel.setFont(new Font("Arial", Font.BOLD, 18));
                    dotLabel.setForeground(trailColor);
                    dotLabel.setHorizontalAlignment(SwingConstants.CENTER);
                    cell.add(dotLabel, BorderLayout.CENTER);
                }
            }

            // Draw player labels on current positions
            for (Map.Entry<String, Point> playerEntry : playerPositions.entrySet()) {
                String player = playerEntry.getKey();
                Point pos = playerEntry.getValue();

                JPanel playerCell = cells[pos.y][pos.x];

                JLabel playerLabel = new JLabel(player);
                playerLabel.setFont(new Font("Arial", Font.BOLD, 12));
                playerLabel.setForeground(Color.BLACK);
                playerLabel.setHorizontalAlignment(SwingConstants.CENTER);
                playerLabel.setVerticalAlignment(SwingConstants.CENTER);  // <-- Add this line

                playerCell.add(playerLabel, BorderLayout.CENTER);  // <-- Add to CENTER
            }

            repaint();
        });
    }

    private void resetOverlay() {
        for (JPanel[] row : cells) {
            for (JPanel panel : row) {
                panel.removeAll();
                panel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200, 220), 1));
                panel.setLayout(new BorderLayout());
            }
        }
    }

    private Color getTrailColor(String playerName) {
        // Assign trail colors per player for clarity
        switch (playerName) {
            case "Player1":
                return new Color(0, 0, 0, 180); // Semi-transparent black
            case "Player2":
                return new Color(255, 255, 255, 180); // Semi-transparent white
            default:
                return Color.GRAY;
        }
    }
}
