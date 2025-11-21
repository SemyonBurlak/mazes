package backend.academy.maze;

import backend.academy.maze.generator.MazeGenerator;
import backend.academy.maze.generator.PrimMazeGenerator;
import backend.academy.maze.generator.Wall;
import backend.academy.maze.solver.AStarSolver;
import backend.academy.maze.solver.BFSSolver;
import backend.academy.maze.solver.Solver;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MazeSolverTest {

    private final MazeGenerator generator = new PrimMazeGenerator(new Random(1337L));
    private Maze maze;
    private Solver solver;

    @Test
    void testAStarSolveMaze() {
        maze = Maze.generateMaze(generator, 5, 5);

         /*
        ╭───────┬───────┬───╮
        │       │▓▓▓    │▓▓▓│
        ├───╮   ├───╴   ╵   │
        │   │   │           │
        │   ╵   ╵   ╶───────┤
        │                   │
        │   ╭───╴   ╶───────┤
        │▓▓▓│            ▓▓▓│
        │   ├───╴   ╶───╮   │
        │   │○○○        │▓▓▓│
        ╰───┴───────────┴───╯
         */
        List<Cell> path = List.of(
            maze.getCell(0, 0),
            maze.getCell(0, 1),
            maze.getCell(1, 1),
            maze.getCell(2, 1),
            maze.getCell(2, 2),
            maze.getCell(3, 2),
            maze.getCell(3, 3),
            maze.getCell(3, 4),
            maze.getCell(4, 4)
        );

        solver = new AStarSolver();
        List<Cell> solvedPath = solver.solve(maze, maze.getCell(0, 0), maze.getCell(4, 4));
        Assertions.assertEquals(solvedPath, path);

        solver = new BFSSolver();
        solvedPath = solver.solve(maze, maze.getCell(0, 0), maze.getCell(4, 4));
        Assertions.assertEquals(solvedPath, path);
    }

    @Test
    void testAStarPathNotFound() {
        maze = Maze.generateMaze(generator, 5, 5);
        maze.setWall(new Wall(maze.getCell(3, 4), maze.getCell(4, 4)));
        /*
        ╭───────┬───────┬───╮
        │       │▓▓▓    │▓▓▓│
        ├───╮   ├───╴   ╵   │
        │   │   │           │
        │   ╵   ╵   ╶───────┤
        │                   │
        │   ╭───╴   ╶───────┤
        │▓▓▓│            ▓▓▓│
        │   ├───╴   ╶───┬───┤
        │   │○○○        │▓▓▓│
        ╰───┴───────────┴───╯
        Unsolvable
         */
        solver = new AStarSolver();
        List<Cell> solvedPath = solver.solve(maze, maze.getCell(0, 0), maze.getCell(4, 4));
        Assertions.assertEquals(solvedPath, List.of());

        solver = new BFSSolver();
        solvedPath = solver.solve(maze, maze.getCell(0, 0), maze.getCell(4, 4));
        Assertions.assertEquals(solvedPath, List.of());
    }
}
