package backend.academy.maze.solver;

import backend.academy.maze.Cell;
import backend.academy.maze.Maze;
import java.util.List;

public interface Solver {
    List<Cell> solve(Maze maze, Cell startCell, Cell endCell);
}
