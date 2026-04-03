package org.sttl.codecoverageexample;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CodeCoverageExampleApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(CodeCoverageExampleApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- Starting N-Queens Solver ---");

        NQueensSolver solver = new NQueensSolver();

        // Let's test a standard 4x4 board
        int n = 4;
        int solutions = solver.solveNQueens(n);

        System.out.println("Board Size: " + n + "x" + n);
        System.out.println("Total Valid Solutions: " + solutions);
        System.out.println("--------------------------------");
    }
}
