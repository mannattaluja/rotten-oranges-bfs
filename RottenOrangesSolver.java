package bfs;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Solves the "Rotten Oranges" grid infection problem using multi-source BFS.
 * Time Complexity: O(M x N) | Space Complexity: O(M x N)
 */
public class RottenOrangesSolver {

    public static final int EMPTY = 0;
    public static final int FRESH = 1;
    public static final int ROTTEN = 2;

    private final int[][] grid;
    private final int rows;
    private final int cols;

    // Each step snapshot stored for GUI animation
    private final java.util.List<int[][]> steps = new java.util.ArrayList<>();

    public RottenOrangesSolver(int[][] grid) {
        this.rows = grid.length;
        this.cols = grid[0].length;
        this.grid = deepCopy(grid);
    }

    /**
     * Runs BFS and records each time-step snapshot.
     * @return minimum minutes to rot all oranges, or -1 if impossible.
     */
    public int solve() {
        Queue<int[]> queue = new LinkedList<>();
        int freshCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == ROTTEN) queue.offer(new int[]{r, c});
                if (grid[r][c] == FRESH) freshCount++;
            }
        }

        steps.add(deepCopy(grid));

        if (freshCount == 0) return 0;

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int minutes = 0;

        while (!queue.isEmpty() && freshCount > 0) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                for (int[] d : dirs) {
                    int nr = cell[0] + d[0];
                    int nc = cell[1] + d[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == FRESH) {
                        grid[nr][nc] = ROTTEN;
                        freshCount--;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
            minutes++;
            steps.add(deepCopy(grid));
        }

        return freshCount == 0 ? minutes : -1;
    }

    public java.util.List<int[][]> getSteps() {
        return steps;
    }

    public static int[][] deepCopy(int[][] original) {
        int[][] copy = new int[original.length][];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone();
        }
        return copy;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
}
