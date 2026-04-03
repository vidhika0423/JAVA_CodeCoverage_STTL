package org.sttl.codecoverageexample;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class CodeCoverageExampleApplicationTests {

    @Test
    void contextLoads() {
    }

    private NQueensSolver solver;

    @BeforeEach
    void setUp() {
        // This runs before every single test, ensuring a fresh instance
        solver = new NQueensSolver();
    }

    @Test
    void testStandardBoard_4x4() {
        // A 4x4 board has exactly 2 distinct solutions
        int result = solver.solveNQueens(4);
        assertEquals(2, result, "A 4x4 board should have 2 solutions.");
    }

    @Test
    void testStandardBoard_8x8() {
        // The classic 8x8 chessboard has exactly 92 distinct solutions
        int result = solver.solveNQueens(8);
        assertEquals(92, result, "An 8x8 board should have 92 solutions.");
    }

    @Test
    void testSmallestBoard_1x1() {
        // A 1x1 board has exactly 1 solution (the queen takes up the whole board)
        int result = solver.solveNQueens(1);
        assertEquals(1, result, "A 1x1 board should have 1 solution.");
    }

    @Test
    void testUnsolvableBoard_2x2() {
        // It is mathematically impossible to place 2 queens on a 2x2 board safely
        int result = solver.solveNQueens(2);
        assertEquals(0, result, "A 2x2 board should have 0 solutions.");
    }

    /* * INTENTIONAL OMISSION:
     * We are NOT testing what happens if solveNQueens(-1) is called.
     * We want our code coverage tool (JaCoCo) to highlight this missing
     * test case in red when we generate the report!
     */
}
