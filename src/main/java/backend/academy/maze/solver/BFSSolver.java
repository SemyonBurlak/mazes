package backend.academy.maze.solver;

import backend.academy.maze.Cell;
import backend.academy.maze.Maze;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class BFSSolver implements Solver {
    @Override
    public List<Cell> solve(Maze maze, Cell startCell, Cell endCell) {
        if (startCell == null || endCell == null) {
            return List.of();  // If start or end cell is null, return an empty path
        }

        Queue<Cell> queue = new LinkedList<>();
        Map<Cell, Cell> cameFrom = new HashMap<>();  // Track the path
        queue.add(startCell);
        cameFrom.put(startCell, null);

        while (!queue.isEmpty()) {
            Cell current = queue.poll();

            // Check if we reached the end cell
            if (current.equals(endCell)) {
                return reconstructPath(cameFrom, endCell);
            }

            // Explore all neighbors
            for (Cell neighbor : maze.getNeighbors(current)) {
                if (maze.isWallBetween(current, neighbor) || cameFrom.containsKey(neighbor)) {
                    continue;  // Skip walls and visited cells
                }
                queue.add(neighbor);
                cameFrom.put(neighbor, current);
            }
        }
        return List.of();  // No path found
    }

    /**
     * Reconstructs the path from the start cell to the end cell by backtracking.
     *
     * @param cameFrom Map of each cell's predecessor
     * @param endCell  The target cell where the path ends
     * @return A list of cells representing the path from start to end
     */
    private List<Cell> reconstructPath(Map<Cell, Cell> cameFrom, Cell endCell) {
        List<Cell> path = new ArrayList<>();
        for (Cell at = endCell; at != null; at = cameFrom.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);
        return path;
    }
}
