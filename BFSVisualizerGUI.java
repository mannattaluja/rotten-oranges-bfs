package bfs;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Random;

/**
 * Swing GUI for the Rotten Oranges BFS Visualizer.
 * Controls: Next Step, Reset, Random Grid
 */
public class BFSVisualizerGUI extends JFrame {

    private static final int CELL = 60;
    private static final int PADDING = 20;

    private static final Color COLOR_EMPTY   = new Color(245, 245, 240);
    private static final Color COLOR_FRESH   = new Color(255, 200, 50);
    private static final Color COLOR_ROTTEN  = new Color(180, 50, 50);
    private static final Color COLOR_GRID_BG = new Color(30, 30, 35);
    private static final Color COLOR_LINE    = new Color(60, 60, 65);

    private int[][] currentGrid;
    private List<int[][]> steps;
    private int stepIndex = 0;
    private int result = Integer.MIN_VALUE;

    private GridPanel gridPanel;
    private JLabel statusLabel;
    private JButton nextBtn;
    private JButton resetBtn;

    public BFSVisualizerGUI() {
        setTitle("Rotten Oranges — BFS Visualizer");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setBackground(COLOR_GRID_BG);
        getContentPane().setBackground(COLOR_GRID_BG);
        setLayout(new BorderLayout(10, 10));

        currentGrid = defaultGrid();
        initSolver();

        gridPanel = new GridPanel();
        add(gridPanel, BorderLayout.CENTER);

        JPanel controls = buildControls();
        add(controls, BorderLayout.SOUTH);

        statusLabel = new JLabel("Press 'Next Step' to animate BFS", SwingConstants.CENTER);
        statusLabel.setForeground(Color.LIGHT_GRAY);
        statusLabel.setFont(new Font("Monospaced", Font.PLAIN, 14));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        add(statusLabel, BorderLayout.NORTH);

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private int[][] defaultGrid() {
        return new int[][]{
            {2, 1, 1},
            {1, 1, 0},
            {0, 1, 1}
        };
    }

    private void initSolver() {
        RottenOrangesSolver solver = new RottenOrangesSolver(currentGrid);
        result = solver.solve();
        steps = solver.getSteps();
        stepIndex = 0;
    }

    private JPanel buildControls() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 10));
        panel.setBackground(COLOR_GRID_BG);

        nextBtn  = styledButton("▶  Next Step");
        resetBtn = styledButton("↺  Reset");
        JButton randomBtn = styledButton("⚄  Random Grid");

        nextBtn.addActionListener(e -> nextStep());
        resetBtn.addActionListener(e -> reset());
        randomBtn.addActionListener(e -> randomGrid());

        panel.add(nextBtn);
        panel.add(resetBtn);
        panel.add(randomBtn);
        return panel;
    }

    private JButton styledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Monospaced", Font.BOLD, 13));
        btn.setBackground(new Color(55, 55, 65));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(90, 90, 100), 1),
            BorderFactory.createEmptyBorder(6, 18, 6, 18)));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void nextStep() {
        if (stepIndex < steps.size() - 1) {
            stepIndex++;
            currentGrid = steps.get(stepIndex);
            gridPanel.repaint();
            int minute = stepIndex;
            if (stepIndex == steps.size() - 1) {
                String msg = result == -1
                    ? "Cannot rot all oranges — isolated fresh oranges remain!"
                    : "Done! All oranges rotted in " + result + " minute" + (result == 1 ? "" : "s") + ".";
                statusLabel.setText(msg);
                nextBtn.setEnabled(false);
            } else {
                statusLabel.setText("Minute " + minute + " — BFS spreading...");
            }
        }
    }

    private void reset() {
        currentGrid = RottenOrangesSolver.deepCopy(steps.get(0));
        stepIndex = 0;
        nextBtn.setEnabled(true);
        statusLabel.setText("Press 'Next Step' to animate BFS");
        gridPanel.repaint();
    }

    private void randomGrid() {
        Random rng = new Random();
        int rows = 3 + rng.nextInt(3);
        int cols = 3 + rng.nextInt(3);
        int[][] grid = new int[rows][cols];
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                grid[r][c] = rng.nextInt(3); // 0, 1, or 2
        currentGrid = grid;
        initSolver();
        currentGrid = RottenOrangesSolver.deepCopy(steps.get(0));
        nextBtn.setEnabled(true);
        statusLabel.setText("New random grid! Press 'Next Step' to animate.");
        gridPanel.revalidate();
        gridPanel.repaint();
        pack();
    }

    // ---- Inner panel for grid drawing ----
    private class GridPanel extends JPanel {
        @Override
        public Dimension getPreferredSize() {
            int rows = currentGrid.length;
            int cols = currentGrid[0].length;
            return new Dimension(cols * CELL + PADDING * 2, rows * CELL + PADDING * 2);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(COLOR_GRID_BG);
            g2.fillRect(0, 0, getWidth(), getHeight());

            int rows = currentGrid.length;
            int cols = currentGrid[0].length;

            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    int x = PADDING + c * CELL;
                    int y = PADDING + r * CELL;
                    int val = currentGrid[r][c];

                    Color fill = switch (val) {
                        case RottenOrangesSolver.FRESH  -> COLOR_FRESH;
                        case RottenOrangesSolver.ROTTEN -> COLOR_ROTTEN;
                        default -> COLOR_EMPTY;
                    };

                    g2.setColor(fill);
                    g2.fillRoundRect(x + 3, y + 3, CELL - 6, CELL - 6, 12, 12);

                    g2.setColor(COLOR_LINE);
                    g2.setStroke(new BasicStroke(1f));
                    g2.drawRoundRect(x + 3, y + 3, CELL - 6, CELL - 6, 12, 12);

                    // Label
                    String label = switch (val) {
                        case RottenOrangesSolver.FRESH  -> "🟡";
                        case RottenOrangesSolver.ROTTEN -> "🔴";
                        default -> "";
                    };
                    if (!label.isEmpty()) {
                        g2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
                        FontMetrics fm = g2.getFontMetrics();
                        int tx = x + (CELL - fm.stringWidth(label)) / 2;
                        int ty = y + (CELL + fm.getAscent()) / 2 - 4;
                        g2.setColor(Color.BLACK);
                        g2.drawString(label, tx, ty);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BFSVisualizerGUI gui = new BFSVisualizerGUI();
            gui.setVisible(true);
        });
    }
}
