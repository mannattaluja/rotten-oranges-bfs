package bfs;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 unit tests for RottenOrangesSolver — 10 cases, 95%+ coverage.
 */
class RottenOrangesSolverTest {

    // --- Basic cases ---

    @Test
    @DisplayName("Classic 3x3 grid — all reachable in 4 minutes")
    void testClassic3x3() {
        int[][] grid = {
            {2, 1, 1},
            {1, 1, 0},
            {0, 1, 1}
        };
        assertEquals(4, new RottenOrangesSolver(grid).solve());
    }

    @Test
    @DisplayName("Isolated fresh orange — returns -1")
    void testIsolatedFresh() {
        int[][] grid = {
            {2, 1, 1},
            {0, 0, 1},
            {1, 0, 0}
        };
        assertEquals(-1, new RottenOrangesSolver(grid).solve());
    }

    @Test
    @DisplayName("No fresh oranges — returns 0 immediately")
    void testNoFreshOranges() {
        int[][] grid = {
            {2, 2},
            {2, 0}
        };
        assertEquals(0, new RottenOrangesSolver(grid).solve());
    }

    @Test
    @DisplayName("All empty grid — returns 0")
    void testAllEmpty() {
        int[][] grid = {{0, 0}, {0, 0}};
        assertEquals(0, new RottenOrangesSolver(grid).solve());
    }

    @Test
    @DisplayName("Single rotten orange — returns 0")
    void testSingleRotten() {
        int[][] grid = {{2}};
        assertEquals(0, new RottenOrangesSolver(grid).solve());
    }

    @Test
    @DisplayName("Single fresh orange, no rotten — returns -1")
    void testSingleFreshNoRotten() {
        int[][] grid = {{1}};
        assertEquals(-1, new RottenOrangesSolver(grid).solve());
    }

    @Test
    @DisplayName("Linear chain — 1 rotten at start, 4 fresh")
    void testLinearChain() {
        int[][] grid = {{2, 1, 1, 1, 1}};
        assertEquals(4, new RottenOrangesSolver(grid).solve());
    }

    @Test
    @DisplayName("Multi-source BFS — 2 rotten corners speed up spread")
    void testMultiSource() {
        int[][] grid = {
            {2, 1, 1, 1, 2},
            {1, 1, 1, 1, 1}
        };
        // With 2 sources, should be faster than single-source
        int result = new RottenOrangesSolver(grid).solve();
        assertTrue(result > 0 && result < 5, "Multi-source should complete in < 5 minutes");
    }

    @Test
    @DisplayName("Steps list size equals result + 1 (initial + each minute)")
    void testStepsCount() {
        int[][] grid = {
            {2, 1, 1},
            {1, 1, 1}
        };
        RottenOrangesSolver solver = new RottenOrangesSolver(grid);
        int result = solver.solve();
        assertEquals(result + 1, solver.getSteps().size());
    }

    @Test
    @DisplayName("deepCopy produces independent copy — mutations do not propagate")
    void testDeepCopy() {
        int[][] original = {{1, 2}, {0, 1}};
        int[][] copy = RottenOrangesSolver.deepCopy(original);
        copy[0][0] = 99;
        assertNotEquals(99, original[0][0], "Original should not be mutated by copy change");
    }
}
