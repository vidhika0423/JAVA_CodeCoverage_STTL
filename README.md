# Java Code Coverage Guide — JaCoCo + JUnit 5

A practical, step-by-step guide for Java developers on measuring and improving code coverage using **JaCoCo 0.8.11**, **JUnit 5**, and **Maven** in a Spring Boot project.

## What's in This Repo

| Path | Description |
|---|---|
| `src/main/java/.../NQueensSolver.java` | Production class — N-Queens solver using recursive backtracking |
| `src/test/java/.../CodeCoverageExampleApplicationTests.java` | JUnit 5 test suite |
| `pom.xml` | Maven build file with JaCoCo plugin configured |

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+

### Run Tests & Generate Coverage Report

```bash
mvn clean test
```

Then open the HTML report in your browser:

```bash
# macOS
open target/site/jacoco/index.html

# Linux
xdg-open target/site/jacoco/index.html

# Windows
start target\site\jacoco\index.html
```

## Coverage Results

| Method | Instruction Coverage | Branch Coverage |
|---|---|---|
| `solveNQueens(int)` | 79% | 66% |
| `placeQueens(int[], int, int)` | 100% | 100% |
| `isSafe(int[], int, int)` | 100% | 100% |
| **Overall** | **91%** | **88%** |

The two gaps are intentional teaching examples — the `n < 0` guard and the `n == 3` branch are left uncovered so JaCoCo highlights them in red/yellow. See the guide PDF for a full walkthrough.

## JaCoCo Colour Reference

| Colour | Meaning |
|---|---|
| 🟢 Green | Fully covered |
| 🟡 Yellow | Partial branch — only one side of a condition was tested |
| 🔴 Red | Not covered |

## Key Concepts

- **Line coverage** — were these source lines executed?
- **Branch coverage** — were all decision paths (if/else) taken?
- **Method coverage** — was this method called at all?
- **Instruction coverage** — individual bytecode instructions hit (JaCoCo's primary metric)

## Industry Guidance

Target **80–90% coverage**. 100% is counterproductive — it leads to trivial tests that inflate the score without verifying real behaviour. Coverage is a safety net, not a scoreboard.

## References

- [JaCoCo Coverage Counters](https://www.jacoco.org/jacoco/trunk/doc/counters.html)
- [JaCoCo Maven Plugin](https://www.jacoco.org/jacoco/trunk/doc/maven.html)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Spring Boot Testing](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.testing)
