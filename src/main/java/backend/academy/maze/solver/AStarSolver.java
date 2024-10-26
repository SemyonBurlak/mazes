package backend.academy.maze.solver;

import backend.academy.maze.Cell;
import backend.academy.maze.Maze;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class AStarSolver implements Solver {


    public List<Cell> solve(Maze maze, Cell startCell, Cell endCell) {

        Map<Cell, Cell> cameFrom = new HashMap<>();

        PriorityQueue<Cell> openSet = new PriorityQueue<>(Comparator.comparingInt(Cell::fCost));
        Set<Cell> closedSet = new HashSet<>();
        startCell.gCost(0);
        startCell.hCost(heuristic(startCell, endCell));
        startCell.calculateFCost();
        openSet.add(startCell);

        while (!openSet.isEmpty()) {
            Cell currCell = openSet.poll();

            if (currCell.equals(endCell)) {
                return reconstructPath(cameFrom, endCell);
            }

            closedSet.add(currCell);

            List<Cell> neighbors = maze.getNeighbors(currCell);
            for (Cell neighbor : neighbors) {
                if (maze.isWallBetween(currCell, neighbor) || closedSet.contains(neighbor)) {
                    continue;
                }

                int tentativeGCost = currCell.gCost() + neighbor.terrain().cellCost();

                if (!openSet.contains(neighbor)) {
                    openSet.add(neighbor);
                }

                if (tentativeGCost < neighbor.gCost()) {
                    openSet.add(neighbor);
                    neighbor.gCost(tentativeGCost);
                    neighbor.hCost(heuristic(neighbor, endCell));
                    cameFrom.put(neighbor, currCell);

                    if (!openSet.contains(neighbor)) {
                        openSet.add(neighbor);
                    } else {
                        openSet.remove(neighbor);
                        openSet.add(neighbor);
                    }
                }
            }
        }
        return List.of();
    }

    private List<Cell> reconstructPath(Map<Cell, Cell> cameFrom, Cell endCell) {
        List<Cell> path = new ArrayList<>();
        Cell current = endCell;
        while (current != null) {
            path.add(current);
            current = cameFrom.get(current);
        }
        Collections.reverse(path);
        return path;
    }

    private int heuristic(Cell startCell, Cell endCell) {
        return Math.abs(startCell.row() - endCell.row()) + Math.abs(startCell.col() - endCell.col());
    }
}


